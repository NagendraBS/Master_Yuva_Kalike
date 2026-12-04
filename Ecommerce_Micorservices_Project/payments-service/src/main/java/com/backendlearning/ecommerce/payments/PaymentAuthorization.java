package com.backendlearning.ecommerce.payments;

import com.backendlearning.ecommerce.checkout.CheckoutInbox;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static com.backendlearning.ecommerce.checkout.CheckoutMessage.Type.AUTHORIZE_PAYMENT;
import static com.backendlearning.ecommerce.checkout.CheckoutMessage.Type.PAYMENT_APPROVED;
import static com.backendlearning.ecommerce.checkout.CheckoutMessage.Type.PAYMENT_DECLINED;

@Service
public class PaymentAuthorization {
    private final JdbcTemplate jdbc;
    private final CheckoutMessaging messaging;
    private final CheckoutInbox inbox;
    private final CheckoutOutbox outbox;

    public PaymentAuthorization(JdbcTemplate jdbc, CheckoutMessaging messaging, CheckoutInbox inbox,
                                CheckoutOutbox outbox) {
        this.jdbc = jdbc;
        this.messaging = messaging;
        this.inbox = inbox;
        this.outbox = outbox;
    }

    @RabbitListener(queues = CheckoutMessaging.PAYMENTS_QUEUE)
    @Transactional
    public void authorize(Message delivery) {
        CheckoutMessage request = messaging.read(delivery);
        if (request.type() != AUTHORIZE_PAYMENT || request.amount() == null || request.amount() <= 0
                || !"INR".equals(request.currency())
                || !("APPROVE".equals(request.paymentMethod()) || "DECLINE".equals(request.paymentMethod()))) {
            throw new IllegalArgumentException("Invalid payment authorization command");
        }
        if (!inbox.claim(request.id())) {
            return;
        }

        boolean approved = "APPROVE".equals(request.paymentMethod());
        int inserted = jdbc.update("""
                INSERT INTO payment_authorization (order_id, amount_minor, currency, status)
                VALUES (?, ?, ?, ?) ON CONFLICT (order_id) DO NOTHING
                """, request.orderId(), request.amount(), request.currency(), approved ? "APPROVED" : "DECLINED");
        if (inserted == 1) {
            outbox.enqueue(new CheckoutMessage(UUID.randomUUID(), request.orderId(),
                    approved ? PAYMENT_APPROVED : PAYMENT_DECLINED, List.of(), request.amount(),
                    request.currency(), null, approved ? null : "PAYMENT_DECLINED"));
        }
    }
}
