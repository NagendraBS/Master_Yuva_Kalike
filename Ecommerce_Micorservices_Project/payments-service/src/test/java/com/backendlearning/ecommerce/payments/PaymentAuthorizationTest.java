package com.backendlearning.ecommerce.payments;

import com.backendlearning.ecommerce.checkout.CheckoutInbox;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutMessage.Type;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.amqp.core.Message;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class PaymentAuthorizationTest {
    private final JdbcTemplate jdbc = mock(JdbcTemplate.class);
    private final CheckoutMessaging messaging = mock(CheckoutMessaging.class);
    private final CheckoutInbox inbox = mock(CheckoutInbox.class);
    private final CheckoutOutbox outbox = mock(CheckoutOutbox.class);
    private final PaymentAuthorization authorization = new PaymentAuthorization(jdbc, messaging, inbox, outbox);
    private final Message delivery = new Message(new byte[0]);

    @ParameterizedTest
    @CsvSource({"APPROVE, APPROVED, PAYMENT_APPROVED", "DECLINE, DECLINED, PAYMENT_DECLINED"})
    void sendsAnOutcomeForANewAuthorization(String method, String storedStatus, Type outcome) {
        CheckoutMessage request = authorizationCommand(method);
        when(messaging.read(delivery)).thenReturn(request);
        when(inbox.claim(request.id())).thenReturn(true);
        when(jdbc.update(anyString(), eq(request.orderId()), eq(request.amount()), eq("INR"), eq(storedStatus)))
                .thenReturn(1);

        authorization.authorize(delivery);

        verify(outbox).enqueue(argThat(result -> result.type() == outcome
                && request.orderId().equals(result.orderId()) && request.amount().equals(result.amount())));
    }

    @Test
    void aRedeliveredCommandDoesNotAuthorizeAgain() {
        CheckoutMessage request = authorizationCommand("APPROVE");
        when(messaging.read(delivery)).thenReturn(request);
        when(inbox.claim(request.id())).thenReturn(false);

        authorization.authorize(delivery);

        verifyNoInteractions(jdbc, outbox);
    }

    private CheckoutMessage authorizationCommand(String method) {
        return new CheckoutMessage(UUID.randomUUID(), UUID.randomUUID(), Type.AUTHORIZE_PAYMENT,
                List.of(), 1_990L, "INR", method, null);
    }
}
