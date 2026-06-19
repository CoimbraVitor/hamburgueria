package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class CouponMinimumTotalValidator extends CouponValidationHandler {
    @Override
    protected boolean isValid(Coupon coupon, Order order, BigDecimal total) {
        return total.compareTo(coupon.minimumTotal()) >= 0;
    }
}
