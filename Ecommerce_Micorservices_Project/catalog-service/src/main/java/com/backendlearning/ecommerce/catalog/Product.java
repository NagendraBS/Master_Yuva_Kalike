package com.backendlearning.ecommerce.catalog;

import java.util.UUID;

public record Product(UUID id, String sku, String name, String description, long priceMinor,
                      String currency, long stock, boolean active) {
    static final String CURRENCY = "INR";
}
