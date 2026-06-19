package br.com.toninburguer;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pedido.edicao.AddItemCommand;
import br.com.toninburguer.pedido.edicao.OrderEditor;
import br.com.toninburguer.pedido.edicao.RemoveItemCommand;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderCommandTest {
    @Test
    void comandoAdicionarItemDeveExecutarAcao() {
        Order order = new Order("Vitor");

        new AddItemCommand(order, TestFixtures.item("Burger", "10.00")).execute();

        assertEquals(1, order.items().size());
    }

    @Test
    void comandoAdicionarItemDeveDesfazerAcao() {
        MenuItem item = TestFixtures.item("Burger", "10.00");
        Order order = TestFixtures.orderWith(item);

        new AddItemCommand(order, item).undo();

        assertEquals(0, order.items().size());
    }

    @Test
    void comandoRemoverItemDeveExecutarAcao() {
        MenuItem item = TestFixtures.item("Burger", "10.00");
        Order order = TestFixtures.orderWith(item);

        new RemoveItemCommand(order, item).execute();

        assertEquals(0, order.items().size());
    }

    @Test
    void editorDeveDesfazerUltimoComando() {
        Order order = new Order("Vitor");
        OrderEditor editor = new OrderEditor();

        editor.run(new AddItemCommand(order, TestFixtures.item("Burger", "10.00")));
        editor.undoLast();

        assertEquals(0, order.items().size());
    }
}
