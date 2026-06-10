package br.com.toninburguer.cardapio;

import java.math.BigDecimal;

public class Side implements MenuItem {
    private final String name;
    private final BigDecimal price;

    public Side(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public BigDecimal price() {
        return price;
    }

}
