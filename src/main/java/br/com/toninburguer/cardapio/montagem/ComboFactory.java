package br.com.toninburguer.cardapio.montagem;

import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.Drink;
import br.com.toninburguer.cardapio.Side;

public interface ComboFactory {
    Burger createBurger();

    Drink createDrink();

    Side createSide();

    default Combo createCombo(String name) {
        return new Combo(name)
                .add(createBurger())
                .add(createSide())
                .add(createDrink());
    }
}
