package br.com.toninburguer.cardapio.montagem;

import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.Ingredient;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BurgerBuilder {
    private String name = "Hamburguer personalizado";
    private BigDecimal basePrice = BigDecimal.ZERO;
    private final List<Ingredient> ingredients = new ArrayList<>();

    public BurgerBuilder named(String name) {
        this.name = name;
        return this;
    }

    public BurgerBuilder basePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
        return this;
    }

    public BurgerBuilder with(Ingredient ingredient) {
        ingredients.add(ingredient);
        return this;
    }

    public Burger build() {
        return new Burger(name, basePrice, ingredients);
    }
}
