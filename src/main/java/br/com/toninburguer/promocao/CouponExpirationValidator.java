package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CouponExpirationValidator extends CouponValidationHandler {
    private final LocalDate date;

    public CouponExpirationValidator(LocalDate date) {
        this.date = date;
    }

    @Override
    protected boolean isValid(Coupon coupon, Order order, BigDecimal total) {
        return !coupon.expiredOn(date);
    }
}
