package com.backendlearning.ecommerce.checkout;

import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Declarables;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.PlatformTransactionManager;
import tools.jackson.databind.ObjectMapper;

import static java.util.Objects.requireNonNull;

@Configuration(proxyBeanMethods = false)
@EnableScheduling
public class CheckoutMessaging {
    public static final String INVENTORY_QUEUE = "ecommerce.inventory";
    public static final String ORDERS_QUEUE = "ecommerce.orders";
    public static final String PAYMENTS_QUEUE = "ecommerce.payments";
    static final String EXCHANGE = "ecommerce.checkout";
    private static final String DEAD_EXCHANGE = "ecommerce.checkout.dead";

    private final ObjectMapper json;

    CheckoutMessaging(ObjectMapper json) {
        this.json = json;
    }

    public CheckoutMessage read(Message message) {
        CheckoutMessage checkout = json.readValue(message.getBody(), CheckoutMessage.class);
        requireNonNull(checkout.id(), "Message id is required");
        requireNonNull(checkout.orderId(), "Order id is required");
        requireNonNull(checkout.type(), "Message type is required");
        return checkout;
    }

    @Bean
    CheckoutInbox checkoutInbox(JdbcTemplate jdbc) {
        return new CheckoutInbox(jdbc);
    }

    @Bean
    CheckoutOutbox checkoutOutbox(JdbcTemplate jdbc) {
        return new CheckoutOutbox(jdbc, json);
    }

    @Bean
    OutboxPublisher outboxPublisher(JdbcTemplate jdbc, RabbitTemplate rabbit, PlatformTransactionManager manager) {
        return new OutboxPublisher(jdbc, rabbit, manager);
    }

    @Bean
    Declarables checkoutTopology() {
        DirectExchange checkout = new DirectExchange(EXCHANGE);
        DirectExchange dead = new DirectExchange(DEAD_EXCHANGE);
        Queue inventory = queue(INVENTORY_QUEUE, "inventory");
        Queue orders = queue(ORDERS_QUEUE, "orders");
        Queue payments = queue(PAYMENTS_QUEUE, "payments");
        Queue deadInventory = QueueBuilder.durable(INVENTORY_QUEUE + ".dead").build();
        Queue deadOrders = QueueBuilder.durable(ORDERS_QUEUE + ".dead").build();
        Queue deadPayments = QueueBuilder.durable(PAYMENTS_QUEUE + ".dead").build();
        return new Declarables(checkout, dead, inventory, orders, payments, deadInventory, deadOrders, deadPayments,
                BindingBuilder.bind(inventory).to(checkout).with("inventory"),
                BindingBuilder.bind(orders).to(checkout).with("orders"),
                BindingBuilder.bind(payments).to(checkout).with("payments"),
                BindingBuilder.bind(deadInventory).to(dead).with("inventory"),
                BindingBuilder.bind(deadOrders).to(dead).with("orders"),
                BindingBuilder.bind(deadPayments).to(dead).with("payments"));
    }

    private Queue queue(String name, String route) {
        return QueueBuilder.durable(name).deadLetterExchange(DEAD_EXCHANGE).deadLetterRoutingKey(route).build();
    }
}
