package br.com.toninburguer.cardapio.adicional;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;

import java.math.BigDecimal;

public abstract class MenuItemExtra implements MenuItem {
    protected final MenuItem item;

    protected MenuItemExtra(MenuItem item) {
        this.item = item;
    }

    @Override
    public String name() {
        return item.name();
    }

    @Override
    public BigDecimal price() {
        return item.price();
    }

    public MenuItem item() {
        return item;
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visitExtra(this);
        item.accept(visitor);
    }
}
