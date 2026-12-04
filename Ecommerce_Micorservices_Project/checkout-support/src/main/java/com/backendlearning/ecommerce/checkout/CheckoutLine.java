package com.backendlearning.ecommerce.checkout;

import java.util.UUID;

public record CheckoutLine(UUID productId, int quantity, Long priceMinor) {
}
