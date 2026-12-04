package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import com.backendlearning.ecommerce.orders.OrderDetails.PaymentMethod;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
class OrdersService {
    static final String CURRENCY = "INR";

    private final OrdersRepository orders;
    private final CheckoutOutbox outbox;

    OrdersService(OrdersRepository orders, CheckoutOutbox outbox) {
        this.orders = orders;
        this.outbox = outbox;
    }

    List<CheckoutLine> cart(String customer) {
        return orders.cartItems(customer);
    }

    @Transactional
    List<CheckoutLine> updateCart(String customer, UUID productId, int quantity) {
        orders.lockCart(customer);
        orders.saveCartItem(customer, productId, quantity);
        return orders.cartItems(customer);
    }

    @Transactional
    void removeCartItem(String customer, UUID productId) {
        orders.lockCart(customer);
        orders.deleteCartItem(customer, productId);
    }

    @Transactional
    OrderDetails checkout(String customer, String key, PaymentMethod method) {
        // Serialize cart changes and checkout attempts for the same customer before taking the snapshot.
        orders.lockCart(customer);
        var original = orders.findByKey(customer, key);
        if (original.isPresent()) {
            if (original.get().paymentMethod() != method) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "This idempotency key was used with a different payment method.");
            }
            return order(customer, original.get().id());
        }

        List<CheckoutLine> snapshot = orders.cartItems(customer);
        if (snapshot.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cannot check out an empty cart.");
        }

        UUID orderId = UUID.randomUUID();
        orders.createOrder(orderId, customer, key, method, CURRENCY, snapshot);
        outbox.enqueue(new CheckoutMessage(UUID.randomUUID(), orderId, CheckoutMessage.Type.RESERVE_INVENTORY,
                snapshot, null, CURRENCY, null, null));
        orders.clearCart(customer);
        return order(customer, orderId);
    }

    OrderDetails order(String customer, UUID orderId) {
        return orders.findOrder(customer, orderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order was not found."));
    }

    List<OrderDetails> orders(String customer) {
        return orders.findOrders(customer);
    }
}
