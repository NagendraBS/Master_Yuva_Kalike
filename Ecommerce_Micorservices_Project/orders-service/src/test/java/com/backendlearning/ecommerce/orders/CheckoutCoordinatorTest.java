package com.backendlearning.ecommerce.orders;

import com.backendlearning.ecommerce.checkout.CheckoutInbox;
import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutMessage.Type;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import com.backendlearning.ecommerce.orders.OrderDetails.PaymentMethod;
import com.backendlearning.ecommerce.orders.OrderDetails.Status;
import com.backendlearning.ecommerce.orders.OrdersRepository.OrderState;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.amqp.core.Message;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class CheckoutCoordinatorTest {
    private final CheckoutMessaging messaging = mock(CheckoutMessaging.class);
    private final CheckoutInbox inbox = mock(CheckoutInbox.class);
    private final CheckoutOutbox outbox = mock(CheckoutOutbox.class);
    private final OrdersRepository orders = mock(OrdersRepository.class);
    private final CheckoutCoordinator coordinator = new CheckoutCoordinator(messaging, inbox, outbox, orders);
    private final Message delivery = new Message(new byte[0]);
    private final UUID orderId = UUID.randomUUID();
    private final UUID productId = UUID.randomUUID();

    @BeforeEach
    void allowNewMessage() {
        when(inbox.claim(any(UUID.class))).thenReturn(true);
    }

    @Test
    void approvedPaymentWaitsForInventoryConfirmation() {
        setState(Status.PENDING_INVENTORY, PaymentMethod.APPROVE, null, null);
        when(orders.orderItems(orderId)).thenReturn(List.of(new CheckoutLine(productId, 2, null)));
        List<CheckoutLine> priced = List.of(new CheckoutLine(productId, 2, 1250L));

        deliver(Type.INVENTORY_RESERVED, priced, null, null);

        verify(orders).savePrices(orderId, priced);
        verify(orders).transition(orderId, Status.PENDING_PAYMENT, 2500L, null);

        setState(Status.PENDING_PAYMENT, PaymentMethod.APPROVE, 2500L, null);
        deliver(Type.PAYMENT_APPROVED, List.of(), 2500L, null);
        verify(orders).transition(orderId, Status.CONFIRMING_INVENTORY, 2500L, null);

        setState(Status.CONFIRMING_INVENTORY, PaymentMethod.APPROVE, 2500L, null);
        deliver(Type.INVENTORY_CONFIRMED, List.of(), null, null);
        verify(orders).transition(orderId, Status.CONFIRMED, 2500L, null);

        var commands = ArgumentCaptor.forClass(CheckoutMessage.class);
        verify(outbox, times(2)).enqueue(commands.capture());
        assertThat(commands.getAllValues()).extracting(CheckoutMessage::type)
                .containsExactly(Type.AUTHORIZE_PAYMENT, Type.CONFIRM_INVENTORY);
        assertThat(commands.getAllValues().get(0).amount()).isEqualTo(2500L);
        assertThat(commands.getAllValues().get(0).paymentMethod()).isEqualTo("APPROVE");
    }

    @Test
    void declinedPaymentBecomesFailedAfterStockIsReleased() {
        String reason = "Simulated decline";
        setState(Status.PENDING_PAYMENT, PaymentMethod.DECLINE, 500L, null);
        deliver(Type.PAYMENT_DECLINED, List.of(), 500L, reason);
        verify(orders).transition(orderId, Status.RELEASING_INVENTORY, 500L, reason);

        var command = ArgumentCaptor.forClass(CheckoutMessage.class);
        verify(outbox).enqueue(command.capture());
        assertThat(command.getValue().type()).isEqualTo(Type.RELEASE_INVENTORY);

        setState(Status.RELEASING_INVENTORY, PaymentMethod.DECLINE, 500L, reason);
        deliver(Type.INVENTORY_RELEASED, List.of(), null, null);
        verify(orders).transition(orderId, Status.FAILED, 500L, reason);
    }

    @Test
    void invalidReservationDoesNotBeginPayment() {
        setState(Status.PENDING_INVENTORY, PaymentMethod.APPROVE, null, null);
        when(orders.orderItems(orderId)).thenReturn(List.of(new CheckoutLine(productId, 2, null)));

        assertThatThrownBy(() -> deliver(Type.INVENTORY_RESERVED, List.of(new CheckoutLine(productId, 3, 500L)), null, null))
                .isInstanceOf(IllegalStateException.class);
        verifyNoInteractions(outbox);
    }

    @Test
    void paymentAmountMismatchDoesNotConfirmStock() {
        setState(Status.PENDING_PAYMENT, PaymentMethod.APPROVE, 2500L, null);

        assertThatThrownBy(() -> deliver(Type.PAYMENT_APPROVED, List.of(), 1250L, null))
                .isInstanceOf(IllegalStateException.class);
        verifyNoInteractions(outbox);
    }

    @Test
    void duplicateReplyDoesNotReadOrChangeOrder() {
        when(inbox.claim(any(UUID.class))).thenReturn(false);
        deliver(Type.PAYMENT_APPROVED, List.of(), 2500L, null);

        verifyNoInteractions(orders, outbox);
    }

    private void deliver(Type type, List<CheckoutLine> items, Long amount, String reason) {
        var reply = new CheckoutMessage(UUID.randomUUID(), orderId, type, items, amount, "INR", null, reason);
        when(messaging.read(delivery)).thenReturn(reply);
        coordinator.onReply(delivery);
    }

    private void setState(Status status, PaymentMethod method, Long amount, String reason) {
        when(orders.lockOrder(orderId)).thenReturn(Optional.of(new OrderState(orderId, status, method, amount, reason)));
    }
}
