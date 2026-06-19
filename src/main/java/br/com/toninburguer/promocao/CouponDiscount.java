package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class CouponDiscount extends DiscountPolicy {
    private final CouponValidationHandler validator;

    public CouponDiscount(CouponValidationHandler validator) {
        this.validator = validator;
    }

    @Override
    protected BigDecimal applyDiscount(Order order, BigDecimal total) {
        return order.coupon()
                .filter(coupon -> validator.validate(coupon, order, total))
                .map(coupon -> total.subtract(coupon.amount()))
                .orElse(total);
    }
}
