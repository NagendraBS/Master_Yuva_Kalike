package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutLine;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record OrderDetails(UUID id, Status status, Long amountMinor, String currency, String failureReason,
                           OffsetDateTime createdAt, List<CheckoutLine> items) {
    public OrderDetails {
        items = List.copyOf(items);
    }

    public enum Status {
        PENDING_INVENTORY, PENDING_PAYMENT, CONFIRMING_INVENTORY, RELEASING_INVENTORY, CONFIRMED, FAILED
    }

    public enum PaymentMethod {
        APPROVE, DECLINE
    }
}
