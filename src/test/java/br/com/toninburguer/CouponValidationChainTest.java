package br.com.toninburguer;

import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.promocao.Coupon;
import br.com.toninburguer.promocao.CouponActiveValidator;
import br.com.toninburguer.promocao.CouponExistsValidator;
import br.com.toninburguer.promocao.CouponExpirationValidator;
import br.com.toninburguer.promocao.CouponMinimumTotalValidator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CouponValidationChainTest {
    @Test
    void deveRejeitarCupomInexistente() {
        boolean valid = new CouponExistsValidator().validate(null, new Order("Vitor"), BigDecimal.ZERO);

        assertEquals(false, valid);
    }

    @Test
    void deveRejeitarCupomInativo() {
        Coupon coupon = TestFixtures.coupon(false, TestFixtures.TODAY.plusDays(1), "20.00");

        boolean valid = new CouponActiveValidator().validate(coupon, new Order("Vitor"), new BigDecimal("30.00"));

        assertEquals(false, valid);
    }

    @Test
    void deveRejeitarCupomExpirado() {
        Coupon coupon = TestFixtures.coupon(true, TestFixtures.TODAY.minusDays(1), "20.00");

        boolean valid = new CouponExpirationValidator(TestFixtures.TODAY).validate(coupon, new Order("Vitor"), new BigDecimal("30.00"));

        assertEquals(false, valid);
    }

    @Test
    void deveRejeitarCupomQuandoPedidoNaoAtingeMinimo() {
        Coupon coupon = TestFixtures.coupon(true, TestFixtures.TODAY.plusDays(1), "40.00");

        boolean valid = new CouponMinimumTotalValidator().validate(coupon, new Order("Vitor"), new BigDecimal("30.00"));

        assertEquals(false, valid);
    }

    @Test
    void deveAceitarCupomValidoNaCadeiaCompleta() {
        Coupon coupon = TestFixtures.coupon(true, TestFixtures.TODAY.plusDays(1), "20.00");

        boolean valid = TestFixtures.couponValidators().validate(coupon, new Order("Vitor"), new BigDecimal("30.00"));

        assertEquals(true, valid);
    }

    @Test
    void devePermitirApenasUmCupomPorPedido() {
        Order order = new Order("Vitor");

        order.applyCoupon(TestFixtures.coupon(true, TestFixtures.TODAY.plusDays(1), "0.00"));

        assertEquals("Pedido ja possui cupom aplicado", messageFromSecondCoupon(order));
    }

    private String messageFromSecondCoupon(Order order) {
        try {
            order.applyCoupon(TestFixtures.coupon(true, TestFixtures.TODAY.plusDays(2), "0.00"));
            return "";
        } catch (IllegalStateException exception) {
            return exception.getMessage();
        }
    }
}
