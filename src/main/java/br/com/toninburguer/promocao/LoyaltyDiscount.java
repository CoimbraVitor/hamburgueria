package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class LoyaltyDiscount extends DiscountPolicy {
    @Override
    protected BigDecimal applyDiscount(Order order, BigDecimal total) {
        if (total.compareTo(new BigDecimal("50.00")) >= 0) {
            return total.multiply(new BigDecimal("0.95"));
        }
        return total;
    }
}
