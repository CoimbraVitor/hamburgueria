package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class StudentDiscount extends DiscountPolicy {
    @Override
    protected BigDecimal applyDiscount(Order order, BigDecimal total) {
        if ("Vitor".equals(order.customer())) {
            return total.multiply(new BigDecimal("0.90"));
        }
        return total;
    }
}
