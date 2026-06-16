package br.com.toninburguer.cardapio.visitor;

import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.Drink;
import br.com.toninburguer.cardapio.Side;
import br.com.toninburguer.cardapio.adicional.MenuItemExtra;

import java.math.BigDecimal;

public class MenuAuditVisitor implements MenuItemVisitor {
    private int burgers;
    private int drinks;
    private int sides;
    private int combos;
    private int extras;
    private BigDecimal total = BigDecimal.ZERO;

    @Override
    public void visitBurger(Burger burger) {
        burgers++;
        total = total.add(burger.price());
    }

    @Override
    public void visitDrink(Drink drink) {
        drinks++;
        total = total.add(drink.price());
    }

    @Override
    public void visitSide(Side side) {
        sides++;
        total = total.add(side.price());
    }

    @Override
    public void visitCombo(Combo combo) {
        combos++;
    }

    @Override
    public void visitExtra(MenuItemExtra extra) {
        extras++;
        total = total.add(extra.price().subtract(extra.item().price()));
    }

    public int burgers() {
        return burgers;
    }

    public int drinks() {
        return drinks;
    }

    public int sides() {
        return sides;
    }

    public int combos() {
        return combos;
    }

    public int extras() {
        return extras;
    }

    public BigDecimal total() {
        return total;
    }
}
