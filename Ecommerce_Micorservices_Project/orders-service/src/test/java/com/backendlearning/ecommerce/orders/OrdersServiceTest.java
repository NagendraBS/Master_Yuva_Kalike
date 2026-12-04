package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import com.backendlearning.ecommerce.orders.OrderDetails.PaymentMethod;
import com.backendlearning.ecommerce.orders.OrderDetails.Status;
import com.backendlearning.ecommerce.orders.OrdersRepository.OrderState;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.web.server.ResponseStatusException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class OrdersServiceTest {
    private static final String CUSTOMER = "customer-subject";
    private static final String KEY = "checkout-idempotency-key";
    private final OrdersRepository orders = mock(OrdersRepository.class);
    private final CheckoutOutbox outbox = mock(CheckoutOutbox.class);
    private final OrdersService service = new OrdersService(orders, outbox);

    @Test
    void checkoutSnapshotsCartBeforeClearingItAndEnqueuesReservation() {
        List<CheckoutLine> cart = List.of(new CheckoutLine(UUID.randomUUID(), 3, null));
        when(orders.cartItems(CUSTOMER)).thenReturn(cart);
        when(orders.findOrder(eq(CUSTOMER), any(UUID.class))).thenAnswer(call -> Optional.of(
                new OrderDetails(call.getArgument(1), Status.PENDING_INVENTORY, null, "INR", null, OffsetDateTime.now(), cart)));

        OrderDetails created = service.checkout(CUSTOMER, KEY, PaymentMethod.APPROVE);

        var sequence = inOrder(orders, outbox);
        sequence.verify(orders).lockCart(CUSTOMER);
        sequence.verify(orders).findByKey(CUSTOMER, KEY);
        sequence.verify(orders).cartItems(CUSTOMER);
        sequence.verify(orders).createOrder(created.id(), CUSTOMER, KEY, PaymentMethod.APPROVE, "INR", cart);
        var command = ArgumentCaptor.forClass(CheckoutMessage.class);
        sequence.verify(outbox).enqueue(command.capture());
        sequence.verify(orders).clearCart(CUSTOMER);
        assertThat(command.getValue().type()).isEqualTo(CheckoutMessage.Type.RESERVE_INVENTORY);
        assertThat(command.getValue().orderId()).isEqualTo(created.id());
        assertThat(command.getValue().items()).isEqualTo(cart);
    }

    @Test
    void replayReturnsOriginalOrderAndRejectsChangingPaymentMethod() {
        UUID id = UUID.randomUUID();
        var original = new OrderDetails(id, Status.CONFIRMED, 250L, "INR", null, OffsetDateTime.now(), List.of());
        when(orders.findByKey(CUSTOMER, KEY))
                .thenReturn(Optional.of(new OrderState(id, Status.CONFIRMED, PaymentMethod.APPROVE, 250L, null)));
        when(orders.findOrder(CUSTOMER, id)).thenReturn(Optional.of(original));

        assertThat(service.checkout(CUSTOMER, KEY, PaymentMethod.APPROVE)).isEqualTo(original);
        assertThatThrownBy(() -> service.checkout(CUSTOMER, KEY, PaymentMethod.DECLINE))
                .isInstanceOfSatisfying(ResponseStatusException.class,
                        error -> assertThat(error.getStatusCode().value()).isEqualTo(409));
        verifyNoInteractions(outbox);
        verify(orders).findOrder(CUSTOMER, id);
    }
}
