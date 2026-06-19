package br.com.toninburguer;

import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pedido.historico.OrderDraftHistory;
import br.com.toninburguer.pedido.historico.OrderSnapshot;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderMementoTest {
    @Test
    void snapshotDeveGuardarNomeDoCliente() {
        OrderSnapshot snapshot = TestFixtures.orderWith(TestFixtures.item("Burger", "10.00")).save();

        assertEquals("Vitor", snapshot.customer());
    }

    @Test
    void historicoDeveGuardarSnapshot() {
        OrderDraftHistory history = new OrderDraftHistory();

        history.push(TestFixtures.orderWith(TestFixtures.item("Burger", "10.00")).save());

        assertEquals(1, history.size());
    }

    @Test
    void pedidoDeveRestaurarNomeDoItemSalvo() {
        Order order = TestFixtures.orderWith(TestFixtures.item("Burger", "10.00"));
        OrderSnapshot snapshot = order.save();

        order.addItem(TestFixtures.item("Batata", "8.00"));
        order.restore(snapshot);

        assertEquals("Burger", order.itemNames().get(0));
    }
}
