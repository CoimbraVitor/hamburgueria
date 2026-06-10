package br.com.toninburguer.cardapio.adicional;

import br.com.toninburguer.cardapio.MenuItem;

import java.math.BigDecimal;

public class ExtraCheese extends MenuItemExtra {
    public ExtraCheese(MenuItem item) {
        super(item);
    }

    @Override
    public String name() {
        return item.name() + " com queijo extra";
    }

    @Override
    public BigDecimal price() {
        return item.price().add(new BigDecimal("3.50"));
    }
}
