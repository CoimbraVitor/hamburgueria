package br.com.toninburguer.cardapio;

import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Burger implements MenuItem, Iterable<Ingredient> {
    private final String name;
    private final BigDecimal basePrice;
    private final List<Ingredient> ingredients;

    public Burger(String name, BigDecimal basePrice, List<Ingredient> ingredients) {
        this.name = name;
        this.basePrice = basePrice;
        this.ingredients = new ArrayList<>(ingredients);
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public BigDecimal price() {
        return ingredients.stream()
                .map(Ingredient::cost)
                .reduce(basePrice, BigDecimal::add);
    }

    public List<Ingredient> ingredients() {
        return Collections.unmodifiableList(ingredients);
    }

    public List<String> ingredientNames() {
        return ingredients.stream().map(Ingredient::name).collect(Collectors.toList());
    }

    @Override
    public Iterator<Ingredient> iterator() {
        return ingredients().iterator();
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visitBurger(this);
    }
}
