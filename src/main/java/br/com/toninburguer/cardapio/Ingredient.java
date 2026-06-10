package br.com.toninburguer.cardapio;

import java.math.BigDecimal;
import java.util.Objects;

public final class Ingredient {
    private final String name;
    private final BigDecimal cost;

    public Ingredient(String name, BigDecimal cost) {
        this.name = name;
        this.cost = cost;
    }

    public String name() {
        return name;
    }

    public BigDecimal cost() {
        return cost;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Ingredient)) {
            return false;
        }
        Ingredient that = (Ingredient) other;
        return Objects.equals(name, that.name) && Objects.equals(cost, that.cost);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, cost);
    }
}
