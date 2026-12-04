package com.backendlearning.ecommerce.checkout;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

public class CheckoutOutbox {
    private final JdbcTemplate jdbc;
    private final ObjectMapper json;

    CheckoutOutbox(JdbcTemplate jdbc, ObjectMapper json) {
        this.jdbc = jdbc;
        this.json = json;
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void enqueue(CheckoutMessage message) {
        jdbc.update("INSERT INTO checkout_outbox (id, route, payload) VALUES (?, ?, ?)",
                message.id(), message.type().route(), json.writeValueAsString(message));
    }
}
