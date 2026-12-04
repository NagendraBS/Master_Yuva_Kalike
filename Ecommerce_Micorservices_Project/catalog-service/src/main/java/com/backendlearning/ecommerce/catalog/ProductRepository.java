package com.backendlearning.ecommerce.catalog;

import java.sql.Types;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
class ProductRepository {
    private static final RowMapper<Product> PRODUCT = (row, rowNum) -> new Product(
            row.getObject("id", UUID.class), row.getString("sku"), row.getString("name"),
            row.getString("description"), row.getLong("price_minor"), Product.CURRENCY,
            row.getLong("stock"), row.getBoolean("active"));
    private static final String SEARCH_FILTER = """
            FROM product
            WHERE active AND (
                strpos(lower(name), lower(:search)) > 0
                OR strpos(lower(sku), lower(:search)) > 0
                OR strpos(lower(description), lower(:search)) > 0
            )
            """;

    private final JdbcClient jdbc;

    ProductRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    ProductPage search(String search, int page, int size) {
        List<Product> products = jdbc.sql("SELECT * " + SEARCH_FILTER + "ORDER BY lower(name), id LIMIT :size OFFSET :offset")
                .param("search", search)
                .param("size", size)
                .param("offset", (long) page * size)
                .query(PRODUCT)
                .list();
        long total = jdbc.sql("SELECT count(*) " + SEARCH_FILTER)
                .param("search", search)
                .query(Long.class)
                .single();
        return new ProductPage(products, page, size, total);
    }

    Optional<Product> findActive(UUID id) {
        return jdbc.sql("SELECT * FROM product WHERE id = :id AND active")
                .param("id", id)
                .query(PRODUCT)
                .optional();
    }

    Product create(ProductInput input) {
        return productValues("""
                INSERT INTO product (id, sku, name, description, price_minor, stock, active)
                VALUES (:id, :sku, :name, :description, :priceMinor, :stock, COALESCE(:active, TRUE))
                RETURNING *
                """, UUID.randomUUID(), input).query(PRODUCT).single();
    }

    Optional<Product> update(UUID id, ProductInput input) {
        return productValues("""
                UPDATE product
                SET sku = :sku, name = :name, description = :description,
                    price_minor = :priceMinor, stock = COALESCE(:stock, stock), active = COALESCE(:active, active)
                WHERE id = :id
                RETURNING *
                """, id, input).query(PRODUCT).optional();
    }

    boolean deactivate(UUID id) {
        return jdbc.sql("UPDATE product SET active = FALSE WHERE id = :id")
                .param("id", id)
                .update() == 1;
    }

    Optional<Product> lock(UUID id) {
        return jdbc.sql("SELECT * FROM product WHERE id = :id FOR UPDATE")
                .param("id", id)
                .query(PRODUCT)
                .optional();
    }

    void adjustStock(UUID id, int difference) {
        jdbc.sql("UPDATE product SET stock = stock + :difference WHERE id = :id")
                .param("difference", difference)
                .param("id", id)
                .update();
    }

    private JdbcClient.StatementSpec productValues(String sql, UUID id, ProductInput input) {
        return jdbc.sql(sql)
                .param("id", id)
                .param("sku", input.sku().toUpperCase(Locale.ROOT))
                .param("name", input.name().strip())
                .param("description", input.description().strip())
                .param("priceMinor", input.priceMinor())
                .param("stock", input.stock(), Types.INTEGER)
                .param("active", input.active(), Types.BOOLEAN);
    }
}
