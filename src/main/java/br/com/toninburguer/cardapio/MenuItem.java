package br.com.toninburguer.cardapio;

import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;

import java.math.BigDecimal;

public interface MenuItem {
    String name();

    BigDecimal price();

    void accept(MenuItemVisitor visitor);
}
