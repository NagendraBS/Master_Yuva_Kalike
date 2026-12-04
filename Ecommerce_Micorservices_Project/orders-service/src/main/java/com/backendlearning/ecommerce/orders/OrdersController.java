package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.orders.OrderDetails.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.net.URI;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
class OrdersController {
    private final OrdersService orders;

    OrdersController(OrdersService orders) {
        this.orders = orders;
    }

    @GetMapping("/cart")
    CartView cart(@AuthenticationPrincipal Jwt principal) {
        return CartView.from(orders.cart(customer(principal)));
    }

    @PutMapping("/cart/items/{productId}")
    CartView updateCart(@AuthenticationPrincipal Jwt principal, @PathVariable UUID productId,
                        @Valid @RequestBody CartUpdate request) {
        return CartView.from(orders.updateCart(customer(principal), productId, request.quantity()));
    }

    @DeleteMapping("/cart/items/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteCartItem(@AuthenticationPrincipal Jwt principal, @PathVariable UUID productId) {
        orders.removeCartItem(customer(principal), productId);
    }

    @PostMapping("/orders")
    ResponseEntity<OrderDetails> checkout(@AuthenticationPrincipal Jwt principal,
                                          @RequestHeader("Idempotency-Key") @NotBlank @Size(max = 128) String key,
                                          @Valid @RequestBody CheckoutRequest request) {
        OrderDetails order = orders.checkout(customer(principal), key, request.paymentMethod());
        return ResponseEntity.accepted().location(URI.create("/api/orders/" + order.id())).body(order);
    }

    @GetMapping("/orders")
    List<OrderDetails> listOrders(@AuthenticationPrincipal Jwt principal) {
        return orders.orders(customer(principal));
    }

    @GetMapping("/orders/{id}")
    OrderDetails order(@AuthenticationPrincipal Jwt principal, @PathVariable UUID id) {
        return orders.order(customer(principal), id);
    }

    private String customer(Jwt principal) {
        String subject = principal.getSubject();
        if (subject == null || subject.isBlank()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Access token is missing a subject.");
        }
        return subject;
    }

    record CartUpdate(@NotNull @Min(1) @Max(999) Integer quantity) {
    }

    record CheckoutRequest(@NotNull PaymentMethod paymentMethod) {
    }

    record CartItem(UUID productId, int quantity) {
    }

    record CartView(List<CartItem> items) {
        static CartView from(List<CheckoutLine> lines) {
            return new CartView(lines.stream().map(line -> new CartItem(line.productId(), line.quantity())).toList());
        }
    }
}
