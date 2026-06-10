package br.com.toninburguer.pedido.edicao;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.pedido.Order;

public class RemoveItemCommand implements OrderCommand {
    private final Order order;
    private final MenuItem item;

    public RemoveItemCommand(Order order, MenuItem item) {
        this.order = order;
        this.item = item;
    }

    @Override
    public void execute() {
        order.removeItem(item.name());
    }

    @Override
    public void undo() {
        order.addItem(item);
    }
}
