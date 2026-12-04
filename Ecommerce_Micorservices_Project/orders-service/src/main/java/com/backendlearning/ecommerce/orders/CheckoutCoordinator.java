package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutInbox;
import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutMessage.Type;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import com.backendlearning.ecommerce.orders.OrderDetails.Status;
import com.backendlearning.ecommerce.orders.OrdersRepository.OrderState;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
class CheckoutCoordinator {
    private static final Map<Type, Status> EXPECTED_STATE = Map.of(
            Type.INVENTORY_RESERVED, Status.PENDING_INVENTORY,
            Type.INVENTORY_REJECTED, Status.PENDING_INVENTORY,
            Type.PAYMENT_APPROVED, Status.PENDING_PAYMENT,
            Type.PAYMENT_DECLINED, Status.PENDING_PAYMENT,
            Type.INVENTORY_CONFIRMED, Status.CONFIRMING_INVENTORY,
            Type.INVENTORY_RELEASED, Status.RELEASING_INVENTORY);

    private final CheckoutMessaging messaging;
    private final CheckoutInbox inbox;
    private final CheckoutOutbox outbox;
    private final OrdersRepository orders;

    CheckoutCoordinator(CheckoutMessaging messaging, CheckoutInbox inbox, CheckoutOutbox outbox, OrdersRepository orders) {
        this.messaging = messaging;
        this.inbox = inbox;
        this.outbox = outbox;
        this.orders = orders;
    }

    @RabbitListener(queues = CheckoutMessaging.ORDERS_QUEUE)
    @Transactional
    public void onReply(Message delivery) {
        CheckoutMessage reply = messaging.read(delivery);
        if (!inbox.claim(reply.id())) {
            return;
        }

        Status expected = EXPECTED_STATE.get(reply.type());
        if (expected == null) {
            throw new IllegalArgumentException("Unexpected message type for Orders: " + reply.type());
        }
        OrderState order = orders.lockOrder(reply.orderId())
                .orElseThrow(() -> new IllegalStateException("Checkout event references an unknown order: " + reply.orderId()));
        if (order.status() != expected) {
            return;
        }

        switch (reply.type()) {
            case INVENTORY_RESERVED -> reservationSucceeded(order, reply);
            case INVENTORY_REJECTED -> orders.transition(order.id(), Status.FAILED, null,
                    failureReason(reply, "Inventory rejected the order."));
            case PAYMENT_APPROVED -> {
                verifyPayment(order, reply);
                orders.transition(order.id(), Status.CONFIRMING_INVENTORY, order.amountMinor(), null);
                enqueueInventoryCommand(order, Type.CONFIRM_INVENTORY);
            }
            case PAYMENT_DECLINED -> {
                verifyPayment(order, reply);
                releaseInventory(order, failureReason(reply, "Payment was declined."));
            }
            case INVENTORY_CONFIRMED -> orders.transition(order.id(), Status.CONFIRMED, order.amountMinor(), null);
            case INVENTORY_RELEASED -> orders.transition(order.id(), Status.FAILED, order.amountMinor(), order.failureReason());
            default -> throw new IllegalStateException("Unhandled checkout event: " + reply.type());
        }
    }

    private void reservationSucceeded(OrderState order, CheckoutMessage reply) {
        List<CheckoutLine> reserved = reply.items();
        verifyReservation(orders.orderItems(order.id()), reserved, reply.currency());
        long total;
        try {
            total = totalAmount(reserved);
        } catch (ArithmeticException overflow) {
            releaseInventory(order, "Order total exceeds the supported amount.");
            return;
        }
        if (reply.amount() != null && reply.amount() != total) {
            throw new IllegalStateException("Inventory returned an inconsistent checkout total.");
        }

        orders.savePrices(order.id(), reserved);
        orders.transition(order.id(), Status.PENDING_PAYMENT, total, null);
        outbox.enqueue(new CheckoutMessage(UUID.randomUUID(), order.id(), Type.AUTHORIZE_PAYMENT, List.of(), total,
                OrdersService.CURRENCY, order.paymentMethod().name(), null));
    }

    private void releaseInventory(OrderState order, String reason) {
        orders.transition(order.id(), Status.RELEASING_INVENTORY, order.amountMinor(), reason);
        enqueueInventoryCommand(order, Type.RELEASE_INVENTORY);
    }

    private void enqueueInventoryCommand(OrderState order, Type command) {
        outbox.enqueue(new CheckoutMessage(UUID.randomUUID(), order.id(), command, List.of(), null,
                OrdersService.CURRENCY, null, null));
    }

    private static void verifyReservation(List<CheckoutLine> ordered, List<CheckoutLine> reserved, String currency) {
        if (!OrdersService.CURRENCY.equals(currency) || reserved == null || reserved.size() != ordered.size()) {
            throw new IllegalStateException("Inventory returned a different currency or item count.");
        }

        Map<UUID, Integer> remaining = new HashMap<>();
        ordered.forEach(line -> remaining.put(line.productId(), line.quantity()));
        for (CheckoutLine line : reserved) {
            Integer quantity = remaining.remove(line.productId());
            if (quantity == null || quantity != line.quantity() || line.priceMinor() == null || line.priceMinor() <= 0) {
                throw new IllegalStateException("Inventory returned unexpected items or prices.");
            }
        }
    }

    private static void verifyPayment(OrderState order, CheckoutMessage reply) {
        if (!OrdersService.CURRENCY.equals(reply.currency()) || !Objects.equals(order.amountMinor(), reply.amount())) {
            throw new IllegalStateException("Payment returned a different amount or currency.");
        }
    }

    private static long totalAmount(List<CheckoutLine> reserved) {
        long total = 0;
        for (CheckoutLine line : reserved) {
            total = Math.addExact(total, Math.multiplyExact(line.priceMinor(), line.quantity()));
        }
        return total;
    }

    private static String failureReason(CheckoutMessage message, String defaultReason) {
        return message.reason() == null || message.reason().isBlank() ? defaultReason : message.reason();
    }
}
