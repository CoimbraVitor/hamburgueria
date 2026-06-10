package br.com.toninburguer.cardapio.catalogo;

import br.com.toninburguer.cardapio.Ingredient;

import java.math.BigDecimal;

public final class IngredientCatalog {
    private IngredientCatalog() {
    }

    public static Ingredient bread() {
        return new Ingredient("Pao brioche", new BigDecimal("2.00"));
    }

    public static Ingredient burgerMeat() {
        return new Ingredient("Carne artesanal", new BigDecimal("8.00"));
    }

    public static Ingredient cheese() {
        return new Ingredient("Queijo cheddar", new BigDecimal("3.00"));
    }

    public static Ingredient bacon() {
        return new Ingredient("Bacon crocante", new BigDecimal("4.00"));
    }

    public static Ingredient salad() {
        return new Ingredient("Salada", new BigDecimal("1.50"));
    }
}
