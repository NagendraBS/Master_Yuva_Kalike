package com.backendlearning.ecommerce.catalog;

import com.backendlearning.ecommerce.checkout.CheckoutInbox;
import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutMessage.Type;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class InventoryListener {
    private static final Comparator<CheckoutLine> PRODUCT_ORDER = Comparator.comparing(CheckoutLine::productId);

    private final JdbcClient jdbc;
    private final ProductRepository products;
    private final CheckoutInbox inbox;
    private final CheckoutOutbox outbox;
    private final CheckoutMessaging messaging;

    InventoryListener(JdbcClient jdbc, ProductRepository products, CheckoutInbox inbox,
                      CheckoutOutbox outbox, CheckoutMessaging messaging) {
        this.jdbc = jdbc;
        this.products = products;
        this.inbox = inbox;
        this.outbox = outbox;
        this.messaging = messaging;
    }

    @RabbitListener(queues = CheckoutMessaging.INVENTORY_QUEUE)
    @Transactional
    public void receive(Message rawMessage) {
        CheckoutMessage command = messaging.read(rawMessage);
        if (!inbox.claim(command.id())) {
            return;
        }
        switch (command.type()) {
            case RESERVE_INVENTORY -> reserve(command.orderId(), command.items());
            case CONFIRM_INVENTORY -> finish(command.orderId(), false);
            case RELEASE_INVENTORY -> finish(command.orderId(), true);
            default -> throw new IllegalArgumentException("Unsupported inventory message: " + command.type());
        }
    }

    private void reserve(UUID orderId, List<CheckoutLine> items) {
        int inserted = jdbc.sql("""
                INSERT INTO inventory_reservation (order_id, status) VALUES (:orderId, 'PENDING')
                ON CONFLICT (order_id) DO NOTHING
                """).param("orderId", orderId).update();
        if (inserted == 0) {
            return;
        }
        if (!validItems(items)) {
            reject(orderId, "Inventory requests must have unique products and positive quantities.");
            return;
        }

        // Every reservation and release acquires product locks in the same order.
        List<CheckoutLine> sortedItems = items.stream().sorted(PRODUCT_ORDER).toList();
        List<CheckoutLine> pricedItems = new ArrayList<>(sortedItems.size());
        for (CheckoutLine item : sortedItems) {
            Product product = products.lock(item.productId()).orElse(null);
            if (product == null || !product.active() || product.stock() < item.quantity()) {
                reject(orderId, "Requested quantity is unavailable for product " + item.productId() + ".");
                return;
            }
            pricedItems.add(new CheckoutLine(product.id(), item.quantity(), product.priceMinor()));
        }

        for (CheckoutLine item : pricedItems) {
            products.adjustStock(item.productId(), -item.quantity());
            jdbc.sql("""
                    INSERT INTO inventory_reservation_item (order_id, product_id, quantity, price_minor)
                    VALUES (:orderId, :productId, :quantity, :priceMinor)
                    """)
                    .param("orderId", orderId)
                    .param("productId", item.productId())
                    .param("quantity", item.quantity())
                    .param("priceMinor", item.priceMinor())
                    .update();
        }
        setStatus(orderId, "RESERVED");
        reply(orderId, Type.INVENTORY_RESERVED, pricedItems, null);
    }

    private static boolean validItems(List<CheckoutLine> items) {
        if (items == null || items.isEmpty()) {
            return false;
        }
        Set<UUID> productIds = new HashSet<>();
        for (CheckoutLine item : items) {
            if (item == null || item.productId() == null || item.quantity() <= 0 || !productIds.add(item.productId())) {
                return false;
            }
        }
        return true;
    }

    private void finish(UUID orderId, boolean release) {
        String status = jdbc.sql("SELECT status FROM inventory_reservation WHERE order_id = :orderId FOR UPDATE")
                .param("orderId", orderId)
                .query(String.class)
                .optional()
                .orElse(null);
        if (!"RESERVED".equals(status)) {
            return;
        }
        if (release) {
            List<CheckoutLine> items = jdbc.sql("""
                    SELECT product_id, quantity, price_minor FROM inventory_reservation_item WHERE order_id = :orderId
                    """)
                    .param("orderId", orderId)
                    .query((row, rowNum) -> new CheckoutLine(row.getObject("product_id", UUID.class),
                            row.getInt("quantity"), row.getLong("price_minor")))
                    .list();
            items.stream().sorted(PRODUCT_ORDER)
                    .forEach(item -> products.adjustStock(item.productId(), item.quantity()));
            setStatus(orderId, "RELEASED");
            reply(orderId, Type.INVENTORY_RELEASED, List.of(), null);
            return;
        }
        setStatus(orderId, "CONFIRMED");
        reply(orderId, Type.INVENTORY_CONFIRMED, List.of(), null);
    }

    private void reject(UUID orderId, String reason) {
        setStatus(orderId, "REJECTED");
        reply(orderId, Type.INVENTORY_REJECTED, List.of(), reason);
    }

    private void setStatus(UUID orderId, String status) {
        jdbc.sql("UPDATE inventory_reservation SET status = :status WHERE order_id = :orderId")
                .param("orderId", orderId)
                .param("status", status)
                .update();
    }

    private void reply(UUID orderId, Type type, List<CheckoutLine> items, String reason) {
        outbox.enqueue(new CheckoutMessage(UUID.randomUUID(), orderId, type, items, null, Product.CURRENCY, null, reason));
    }
}
