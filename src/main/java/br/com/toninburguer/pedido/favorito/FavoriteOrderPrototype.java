package br.com.toninburguer.pedido.favorito;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;
import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class FavoriteOrderPrototype {
    private final List<MenuItem> items = new ArrayList<>();

    public FavoriteOrderPrototype(Order order) {
        order.items().forEach(item -> items.add(new FavoriteItem(item.name(), item.price())));
    }

    public Order copyFor(String customer) {
        Order copy = new Order(customer);
        items.forEach(copy::addItem);
        return copy;
    }

    private static class FavoriteItem implements MenuItem {
        private final String name;
        private final BigDecimal price;

        private FavoriteItem(String name, BigDecimal price) {
            this.name = name;
            this.price = price;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public BigDecimal price() {
            return price;
        }

        @Override
        public void accept(MenuItemVisitor visitor) {
            // O item favorito preserva apenas os dados necessários para repetir o pedido.
        }
    }
}
