package br.com.toninburguer.cardapio.montagem;

import br.com.toninburguer.cardapio.montagem.BurgerBuilder;
import br.com.toninburguer.cardapio.catalogo.IngredientCatalog;
import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.Drink;
import br.com.toninburguer.cardapio.Side;

import java.math.BigDecimal;

public class ClassicComboFactory implements ComboFactory {
    @Override
    public Burger createBurger() {
        return new BurgerBuilder()
                .named("Tonin Classico")
                .basePrice(new BigDecimal("6.00"))
                .with(IngredientCatalog.bread())
                .with(IngredientCatalog.burgerMeat())
                .with(IngredientCatalog.cheese())
                .build();
    }

    @Override
    public Drink createDrink() {
        return new Drink("Refrigerante lata", new BigDecimal("6.00"));
    }

    @Override
    public Side createSide() {
        return new Side("Batata pequena", new BigDecimal("8.00"));
    }
}
