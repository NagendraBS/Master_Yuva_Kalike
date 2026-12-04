package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.orders.OrderDetails.PaymentMethod;
import com.backendlearning.ecommerce.orders.OrderDetails.Status;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
class OrdersRepository {
    private static final String ORDER_DETAILS = """
            SELECT o.id, o.status, o.amount_minor, o.currency, o.failure_reason, o.created_at,
                   l.product_id, l.quantity, l.price_minor
            FROM customer_order o LEFT JOIN order_line l ON l.order_id = o.id
            WHERE o.customer_subject = ?
            """;
    private static final String ORDER_DETAILS_SORT = " ORDER BY o.created_at DESC, o.id DESC, l.product_id";

    private final JdbcTemplate jdbc;

    OrdersRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    void lockCart(String customer) {
        jdbc.update("INSERT INTO customer_cart (customer_subject) VALUES (?) ON CONFLICT DO NOTHING", customer);
        jdbc.queryForObject("SELECT customer_subject FROM customer_cart WHERE customer_subject = ? FOR UPDATE",
                String.class, customer);
    }

    List<CheckoutLine> cartItems(String customer) {
        return jdbc.query("""
                SELECT product_id, quantity FROM cart_line WHERE customer_subject = ? ORDER BY product_id
                """, (rs, row) -> new CheckoutLine(rs.getObject("product_id", UUID.class), rs.getInt("quantity"), null),
                customer);
    }

    void saveCartItem(String customer, UUID productId, int quantity) {
        jdbc.update("""
                INSERT INTO cart_line (customer_subject, product_id, quantity) VALUES (?, ?, ?)
                ON CONFLICT (customer_subject, product_id) DO UPDATE SET quantity = EXCLUDED.quantity
                """, customer, productId, quantity);
    }

    void deleteCartItem(String customer, UUID productId) {
        jdbc.update("DELETE FROM cart_line WHERE customer_subject = ? AND product_id = ?", customer, productId);
    }

    void clearCart(String customer) {
        jdbc.update("DELETE FROM cart_line WHERE customer_subject = ?", customer);
    }

    Optional<OrderState> findByKey(String customer, String idempotencyKey) {
        return jdbc.query("""
                SELECT id, status, payment_method, amount_minor, failure_reason
                FROM customer_order WHERE customer_subject = ? AND idempotency_key = ?
                """, OrdersRepository::readState, customer, idempotencyKey).stream().findFirst();
    }

    void createOrder(UUID orderId, String customer, String key, PaymentMethod method, String currency,
                     List<CheckoutLine> items) {
        jdbc.update("""
                INSERT INTO customer_order (id, customer_subject, idempotency_key, status, payment_method, currency)
                VALUES (?, ?, ?, ?, ?, ?)
                """, orderId, customer, key, Status.PENDING_INVENTORY.name(), method.name(), currency);
        jdbc.batchUpdate("INSERT INTO order_line (order_id, product_id, quantity) VALUES (?, ?, ?)", items,
                items.size(), (statement, item) -> {
                    statement.setObject(1, orderId);
                    statement.setObject(2, item.productId());
                    statement.setInt(3, item.quantity());
                });
    }

    Optional<OrderDetails> findOrder(String customer, UUID id) {
        return jdbc.query(ORDER_DETAILS + " AND o.id = ?" + ORDER_DETAILS_SORT, OrdersRepository::readOrders,
                customer, id).stream().findFirst();
    }

    List<OrderDetails> findOrders(String customer) {
        return jdbc.query(ORDER_DETAILS + ORDER_DETAILS_SORT, OrdersRepository::readOrders, customer);
    }

    Optional<OrderState> lockOrder(UUID id) {
        return jdbc.query("""
                SELECT id, status, payment_method, amount_minor, failure_reason
                FROM customer_order WHERE id = ? FOR UPDATE
                """, OrdersRepository::readState, id).stream().findFirst();
    }

    List<CheckoutLine> orderItems(UUID id) {
        return jdbc.query("SELECT product_id, quantity, price_minor FROM order_line WHERE order_id = ?",
                (rs, row) -> readLine(rs), id);
    }

    void savePrices(UUID id, List<CheckoutLine> items) {
        jdbc.batchUpdate("UPDATE order_line SET price_minor = ? WHERE order_id = ? AND product_id = ?", items,
                items.size(), (statement, item) -> {
                    statement.setLong(1, item.priceMinor());
                    statement.setObject(2, id);
                    statement.setObject(3, item.productId());
                });
    }

    void transition(UUID id, Status status, Long amountMinor, String reason) {
        jdbc.update("UPDATE customer_order SET status = ?, amount_minor = ?, failure_reason = ? WHERE id = ?",
                status.name(), amountMinor, reason, id);
    }

    private static OrderState readState(ResultSet rs, int row) throws SQLException {
        return new OrderState(rs.getObject("id", UUID.class), Status.valueOf(rs.getString("status")),
                PaymentMethod.valueOf(rs.getString("payment_method")), rs.getObject("amount_minor", Long.class),
                rs.getString("failure_reason"));
    }

    private static List<OrderDetails> readOrders(ResultSet rs) throws SQLException {
        var orders = new ArrayList<OrderDetails>();
        if (!rs.next()) {
            return orders;
        }

        do {
            UUID id = rs.getObject("id", UUID.class);
            Status status = Status.valueOf(rs.getString("status"));
            Long amount = rs.getObject("amount_minor", Long.class);
            String currency = rs.getString("currency");
            String failureReason = rs.getString("failure_reason");
            OffsetDateTime createdAt = rs.getObject("created_at", OffsetDateTime.class);
            var items = new ArrayList<CheckoutLine>();

            boolean hasMore;
            do {
                if (rs.getObject("product_id") != null) {
                    items.add(readLine(rs));
                }
                hasMore = rs.next();
            } while (hasMore && id.equals(rs.getObject("id", UUID.class)));

            orders.add(new OrderDetails(id, status, amount, currency, failureReason, createdAt, items));
            if (!hasMore) {
                return orders;
            }
        } while (true);
    }

    private static CheckoutLine readLine(ResultSet rs) throws SQLException {
        return new CheckoutLine(rs.getObject("product_id", UUID.class), rs.getInt("quantity"),
                rs.getObject("price_minor", Long.class));
    }

    record OrderState(UUID id, Status status, PaymentMethod paymentMethod, Long amountMinor, String failureReason) {
    }
}
