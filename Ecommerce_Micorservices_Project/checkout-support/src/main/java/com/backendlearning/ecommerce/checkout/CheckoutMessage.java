package com.backendlearning.ecommerce.checkout;

import java.util.List;
import java.util.UUID;

public record CheckoutMessage(UUID id, UUID orderId, Type type, List<CheckoutLine> items, Long amount,
                              String currency, String paymentMethod, String reason) {
    public CheckoutMessage {
        items = items == null ? List.of() : List.copyOf(items);
    }

    public enum Type {
        RESERVE_INVENTORY("inventory"),
        INVENTORY_RESERVED("orders"),
        INVENTORY_REJECTED("orders"),
        AUTHORIZE_PAYMENT("payments"),
        PAYMENT_APPROVED("orders"),
        PAYMENT_DECLINED("orders"),
        CONFIRM_INVENTORY("inventory"),
        INVENTORY_CONFIRMED("orders"),
        RELEASE_INVENTORY("inventory"),
        INVENTORY_RELEASED("orders");

        private final String route;

        Type(String route) {
            this.route = route;
        }

        String route() {
            return route;
        }
    }
}
