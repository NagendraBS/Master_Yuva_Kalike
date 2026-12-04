package com.backendlearning.ecommerce.checkout;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public class CheckoutInbox {
    private final JdbcTemplate jdbc;

    CheckoutInbox(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public boolean claim(UUID id) {
        return jdbc.update("INSERT INTO checkout_inbox (id) VALUES (?) ON CONFLICT DO NOTHING", id) == 1;
    }
}
