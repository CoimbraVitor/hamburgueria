package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public abstract class DiscountPolicy {
    private DiscountPolicy next;

    public DiscountPolicy linkWith(DiscountPolicy next) {
        this.next = next;
        return next;
    }

    public BigDecimal apply(Order order, BigDecimal total) {
        BigDecimal current = applyDiscount(order, total);
        if (next == null) {
            return current;
        }
        return next.apply(order, current);
    }

    protected abstract BigDecimal applyDiscount(Order order, BigDecimal total);
}
