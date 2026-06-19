package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public abstract class DiscountPolicy {
    public BigDecimal apply(Order order, BigDecimal total) {
        return applyDiscount(order, total);
    }

    protected abstract BigDecimal applyDiscount(Order order, BigDecimal total);
}
