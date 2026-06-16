package br.com.toninburguer.cardapio.visitor;

import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.Drink;
import br.com.toninburguer.cardapio.Side;
import br.com.toninburguer.cardapio.adicional.MenuItemExtra;

public interface MenuItemVisitor {
    void visitBurger(Burger burger);

    void visitDrink(Drink drink);

    void visitSide(Side side);

    void visitCombo(Combo combo);

    void visitExtra(MenuItemExtra extra);
}
