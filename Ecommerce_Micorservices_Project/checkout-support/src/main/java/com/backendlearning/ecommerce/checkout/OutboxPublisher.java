package com.backendlearning.ecommerce.checkout;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

class OutboxPublisher {
    private static final Logger log = LoggerFactory.getLogger(OutboxPublisher.class);
    private final JdbcTemplate jdbc;
    private final RabbitTemplate rabbit;
    private final TransactionTemplate transaction;

    OutboxPublisher(JdbcTemplate jdbc, RabbitTemplate rabbit, PlatformTransactionManager manager) {
        this.jdbc = jdbc;
        this.rabbit = rabbit;
        this.transaction = new TransactionTemplate(manager);
    }

    @Scheduled(fixedDelayString = "${checkout.outbox.delay-ms:500}")
    public void publish() {
        for (int i = 0; i < 20 && !Thread.currentThread().isInterrupted(); i++) {
            if (!Boolean.TRUE.equals(transaction.execute(status -> publishOne()))) {
                return;
            }
        }
    }

    private boolean publishOne() {
        List<PendingMessage> messages = jdbc.query("""
                SELECT id, route, payload, attempts FROM checkout_outbox
                WHERE published_at IS NULL AND available_at <= CURRENT_TIMESTAMP
                ORDER BY available_at, id LIMIT 1 FOR UPDATE SKIP LOCKED
                """, (row, number) -> new PendingMessage(row.getObject("id", UUID.class), row.getString("route"),
                row.getString("payload"), row.getInt("attempts")));
        if (messages.isEmpty()) {
            return false;
        }
        PendingMessage message = messages.get(0);
        if (send(message)) {
            jdbc.update("UPDATE checkout_outbox SET published_at = CURRENT_TIMESTAMP WHERE id = ?", message.id());
        } else {
            int delay = 1 << Math.min(message.attempts(), 6);
            jdbc.update("""
                    UPDATE checkout_outbox SET attempts = attempts + 1,
                        available_at = CURRENT_TIMESTAMP + CAST(? AS integer) * INTERVAL '1 second'
                    WHERE id = ?
                    """, delay, message.id());
        }
        return true;
    }

    private boolean send(PendingMessage message) {
        CorrelationData correlation = new CorrelationData(UUID.randomUUID().toString());
        try {
            rabbit.send(CheckoutMessaging.EXCHANGE, message.route(), MessageBuilder
                    .withBody(message.payload().getBytes(StandardCharsets.UTF_8))
                    .setContentType(MessageProperties.CONTENT_TYPE_JSON)
                    .setMessageId(message.id().toString())
                    .setDeliveryMode(MessageDeliveryMode.PERSISTENT)
                    .build(), correlation);
            CorrelationData.Confirm confirmation = correlation.getFuture().get(5, TimeUnit.SECONDS);
            if (confirmation.ack() && correlation.getReturned() == null) {
                return true;
            }
            log.warn("Broker did not route checkout message {}", message.id());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } catch (RuntimeException | ExecutionException | TimeoutException exception) {
            log.warn("Checkout message {} is pending after publish attempt: {}", message.id(), exception.getMessage());
        }
        return false;
    }

    private record PendingMessage(UUID id, String route, String payload, int attempts) {
    }
}
