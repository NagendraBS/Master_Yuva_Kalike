package com.backendlearning.ecommerce.catalog;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.util.UUID;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/products")
class ProductController {
    private final ProductRepository products;

    ProductController(ProductRepository products) {
        this.products = products;
    }

    @GetMapping
    ProductPage browse(@RequestParam(name = "q", defaultValue = "") @Size(max = 200) String query,
                       @RequestParam(defaultValue = "0") @Min(0) int page,
                       @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) {
        return products.search(query.strip(), page, size);
    }

    @GetMapping("/{id}")
    Product get(@PathVariable UUID id) {
        return products.findActive(id).orElseThrow(ProductController::notFound);
    }

    @PostMapping
    ResponseEntity<Product> create(@Valid @RequestBody ProductInput input) {
        if (input.stock() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "An initial stock quantity is required.");
        }
        Product product = products.create(input);
        return ResponseEntity.created(URI.create("/api/products/" + product.id())).body(product);
    }

    @PutMapping("/{id}")
    Product update(@PathVariable UUID id, @Valid @RequestBody ProductInput input) {
        return products.update(id, input).orElseThrow(ProductController::notFound);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deactivate(@PathVariable UUID id) {
        if (!products.deactivate(id)) {
            throw notFound();
        }
    }

    @ExceptionHandler(DuplicateKeyException.class)
    ProblemDetail duplicateSku() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "That SKU is already in use.");
    }

    private static ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found.");
    }
}
