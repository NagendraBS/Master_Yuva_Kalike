package com.backendlearning.ecommerce.catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.startsWith;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import com.backendlearning.ecommerce.checkout.CheckoutInbox;
import com.backendlearning.ecommerce.checkout.CheckoutLine;
import com.backendlearning.ecommerce.checkout.CheckoutMessage;
import com.backendlearning.ecommerce.checkout.CheckoutMessage.Type;
import com.backendlearning.ecommerce.checkout.CheckoutMessaging;
import com.backendlearning.ecommerce.checkout.CheckoutOutbox;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.ArgumentMatchers;
import org.mockito.InOrder;
import org.springframework.amqp.core.Message;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;

class InventoryListenerTest {
    private static final UUID ORDER = UUID.fromString("00000000-0000-0000-0000-000000000100");
    private static final UUID FIRST = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final UUID SECOND = UUID.fromString("00000000-0000-0000-0000-000000000002");

    private final JdbcClient jdbc = mock(JdbcClient.class, RETURNS_DEEP_STUBS);
    private final ProductRepository products = mock(ProductRepository.class);
    private final CheckoutInbox inbox = mock(CheckoutInbox.class);
    private final CheckoutOutbox outbox = mock(CheckoutOutbox.class);
    private final CheckoutMessaging messaging = mock(CheckoutMessaging.class);
    private final InventoryListener listener = new InventoryListener(jdbc, products, inbox, outbox, messaging);

    @Test
    void locksProductsInOrderAndPublishesTheLockedPrices() {
        when(jdbc.sql(startsWith("INSERT INTO inventory_reservation (")).param("orderId", ORDER).update())
                .thenReturn(1);
        when(products.lock(FIRST)).thenReturn(Optional.of(product(FIRST, 1200, 1)));
        when(products.lock(SECOND)).thenReturn(Optional.of(product(SECOND, 2400, 4)));

        listener.receive(command(Type.RESERVE_INVENTORY, List.of(
                new CheckoutLine(SECOND, 3, null), new CheckoutLine(FIRST, 1, null))));

        InOrder stock = inOrder(products);
        stock.verify(products).lock(FIRST);
        stock.verify(products).lock(SECOND);
        stock.verify(products).adjustStock(FIRST, -1);
        stock.verify(products).adjustStock(SECOND, -3);
        CheckoutMessage message = reply();
        assertThat(message.type()).isEqualTo(Type.INVENTORY_RESERVED);
        assertThat(message.currency()).isEqualTo("INR");
        assertThat(message.items()).containsExactly(
                new CheckoutLine(FIRST, 1, 1200L), new CheckoutLine(SECOND, 3, 2400L));
    }

    @Test
    void rejectingOneItemLeavesEveryProductStockUntouched() {
        when(jdbc.sql(startsWith("INSERT INTO inventory_reservation (")).param("orderId", ORDER).update())
                .thenReturn(1);
        when(products.lock(FIRST)).thenReturn(Optional.of(product(FIRST, 1200, 2)));
        when(products.lock(SECOND)).thenReturn(Optional.of(product(SECOND, 2400, 1)));

        listener.receive(command(Type.RESERVE_INVENTORY, List.of(
                new CheckoutLine(FIRST, 2, null), new CheckoutLine(SECOND, 2, null))));

        verify(products).lock(FIRST);
        verify(products).lock(SECOND);
        verifyNoMoreInteractions(products);
        CheckoutMessage message = reply();
        assertThat(message.type()).isEqualTo(Type.INVENTORY_REJECTED);
        assertThat(message.reason()).contains(SECOND.toString());
    }

    @Test
    void releasesStockOnceAcrossDifferentCommandsForTheSameOrder() {
        when(jdbc.sql(startsWith("SELECT status FROM inventory_reservation")).param("orderId", ORDER)
                .query(String.class).optional()).thenReturn(Optional.of("RESERVED"), Optional.of("RELEASED"));
        when(jdbc.sql(startsWith("SELECT product_id, quantity, price_minor")).param("orderId", ORDER)
                .query(ArgumentMatchers.<RowMapper<CheckoutLine>>any()).list())
                .thenReturn(List.of(new CheckoutLine(SECOND, 3, 2400L), new CheckoutLine(FIRST, 1, 1200L)));

        listener.receive(command(Type.RELEASE_INVENTORY, List.of()));
        listener.receive(command(Type.RELEASE_INVENTORY, List.of()));

        InOrder stock = inOrder(products);
        stock.verify(products).adjustStock(FIRST, 1);
        stock.verify(products).adjustStock(SECOND, 3);
        verifyNoMoreInteractions(products);
        assertThat(reply().type()).isEqualTo(Type.INVENTORY_RELEASED);
    }

    @Test
    void confirmationKeepsTheDeductionAndPreventsRelease() {
        when(jdbc.sql(startsWith("SELECT status FROM inventory_reservation")).param("orderId", ORDER)
                .query(String.class).optional()).thenReturn(Optional.of("RESERVED"), Optional.of("CONFIRMED"));

        listener.receive(command(Type.CONFIRM_INVENTORY, List.of()));
        listener.receive(command(Type.RELEASE_INVENTORY, List.of()));

        verifyNoInteractions(products);
        assertThat(reply().type()).isEqualTo(Type.INVENTORY_CONFIRMED);
    }

    private Message command(Type type, List<CheckoutLine> items) {
        UUID id = UUID.randomUUID();
        Message raw = new Message(id.toString().getBytes(StandardCharsets.UTF_8));
        when(messaging.read(raw)).thenReturn(new CheckoutMessage(id, ORDER, type, items, null, null, null, null));
        when(inbox.claim(id)).thenReturn(true);
        return raw;
    }

    private CheckoutMessage reply() {
        ArgumentCaptor<CheckoutMessage> event = ArgumentCaptor.forClass(CheckoutMessage.class);
        verify(outbox).enqueue(event.capture());
        return event.getValue();
    }

    private static Product product(UUID id, long price, long stock) {
        return new Product(id, "TEST", "Test product", "", price, "INR", stock, true);
    }
}
