package br.com.toninburguer.cardapio.catalogo;

import br.com.toninburguer.cardapio.Ingredient;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public final class IngredientCatalog {
    private static final Map<String, Ingredient> INGREDIENTS = new HashMap<>();

    private IngredientCatalog() {
    }

    public static Ingredient bread() {
        return ingredient("bread", "Pao brioche", new BigDecimal("2.00"));
    }

    public static Ingredient burgerMeat() {
        return ingredient("burgerMeat", "Carne artesanal", new BigDecimal("8.00"));
    }

    public static Ingredient cheese() {
        return ingredient("cheese", "Queijo cheddar", new BigDecimal("3.00"));
    }

    public static Ingredient bacon() {
        return ingredient("bacon", "Bacon crocante", new BigDecimal("4.00"));
    }

    public static Ingredient salad() {
        return ingredient("salad", "Salada", new BigDecimal("1.50"));
    }

    private static Ingredient ingredient(String key, String name, BigDecimal cost) {
        return INGREDIENTS.computeIfAbsent(key, ignored -> new Ingredient(name, cost));
    }
}
