package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public abstract class CouponValidationHandler {
    private CouponValidationHandler next;

    public CouponValidationHandler linkWith(CouponValidationHandler next) {
        this.next = next;
        return next;
    }

    public boolean validate(Coupon coupon, Order order, BigDecimal total) {
        if (!isValid(coupon, order, total)) {
            return false;
        }
        if (next == null) {
            return true;
        }
        return next.validate(coupon, order, total);
    }

    protected abstract boolean isValid(Coupon coupon, Order order, BigDecimal total);
}
