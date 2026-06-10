package br.com.toninburguer.cardapio.adicional;

import br.com.toninburguer.cardapio.MenuItem;

import java.math.BigDecimal;

public class CrispyBacon extends MenuItemExtra {
    public CrispyBacon(MenuItem item) {
        super(item);
    }

    @Override
    public String name() {
        return item.name() + " com bacon crocante";
    }

    @Override
    public BigDecimal price() {
        return item.price().add(new BigDecimal("4.00"));
    }
}
