package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class CouponDiscount extends DiscountPolicy {
    private final String couponOwner;

    public CouponDiscount(String couponOwner) {
        this.couponOwner = couponOwner;
    }

    @Override
    protected BigDecimal applyDiscount(Order order, BigDecimal total) {
        if (couponOwner.equals(order.customer())) {
            return total.subtract(new BigDecimal("5.00"));
        }
        return total;
    }
}
