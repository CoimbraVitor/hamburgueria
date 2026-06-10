package br.com.toninburguer.cardapio.montagem;

import br.com.toninburguer.cardapio.montagem.BurgerBuilder;
import br.com.toninburguer.cardapio.catalogo.IngredientCatalog;
import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.Drink;
import br.com.toninburguer.cardapio.Side;

import java.math.BigDecimal;

public class GourmetComboFactory implements ComboFactory {
    @Override
    public Burger createBurger() {
        return new BurgerBuilder()
                .named("Tonin Gourmet")
                .basePrice(new BigDecimal("10.00"))
                .with(IngredientCatalog.bread())
                .with(IngredientCatalog.burgerMeat())
                .with(IngredientCatalog.cheese())
                .with(IngredientCatalog.bacon())
                .with(IngredientCatalog.salad())
                .build();
    }

    @Override
    public Drink createDrink() {
        return new Drink("Suco natural", new BigDecimal("9.00"));
    }

    @Override
    public Side createSide() {
        return new Side("Batata rustica", new BigDecimal("12.00"));
    }
}
