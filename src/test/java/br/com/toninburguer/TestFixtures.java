package br.com.toninburguer;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.promocao.Coupon;
import br.com.toninburguer.promocao.CouponActiveValidator;
import br.com.toninburguer.promocao.CouponExistsValidator;
import br.com.toninburguer.promocao.CouponExpirationValidator;
import br.com.toninburguer.promocao.CouponMinimumTotalValidator;
import br.com.toninburguer.promocao.CouponValidationHandler;

import java.math.BigDecimal;
import java.time.LocalDate;

final class TestFixtures {
    static final LocalDate TODAY = LocalDate.of(2026, 6, 19);

    private TestFixtures() {
    }

    static MenuItem item(String name, String price) {
        return new FixedMenuItem(name, new BigDecimal(price));
    }

    static Order orderWith(MenuItem item) {
        Order order = new Order("Vitor");
        order.addItem(item);
        return order;
    }

    static Coupon coupon(boolean active, LocalDate expiresAt, String minimumTotal) {
        return new Coupon("BURGER5", new BigDecimal("5.00"), active, expiresAt, new BigDecimal(minimumTotal));
    }

    static CouponValidationHandler couponValidators() {
        CouponValidationHandler validators = new CouponExistsValidator();
        validators.linkWith(new CouponActiveValidator())
                .linkWith(new CouponExpirationValidator(TODAY))
                .linkWith(new CouponMinimumTotalValidator());
        return validators;
    }

    private static class FixedMenuItem implements MenuItem {
        private final String name;
        private final BigDecimal price;

        private FixedMenuItem(String name, BigDecimal price) {
            this.name = name;
            this.price = price;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public BigDecimal price() {
            return price;
        }

        @Override
        public void accept(MenuItemVisitor visitor) {
        }
    }
}
