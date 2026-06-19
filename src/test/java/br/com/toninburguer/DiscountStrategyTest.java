package br.com.toninburguer;

import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.promocao.CouponDiscount;
import br.com.toninburguer.promocao.ExpressionDiscount;
import br.com.toninburguer.promocao.LoyaltyDiscount;
import br.com.toninburguer.promocao.StudentDiscount;
import br.com.toninburguer.promocao.interpretador.CustomerExpression;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountStrategyTest {
    @Test
    void descontoEstudanteDeveReduzirTotalDoVitor() {
        BigDecimal total = new StudentDiscount().apply(new Order("Vitor"), new BigDecimal("20.00"));

        assertEquals(new BigDecimal("18.0000"), total);
    }

    @Test
    void descontoFidelidadeDeveReduzirTotalAcimaDeCinquenta() {
        BigDecimal total = new LoyaltyDiscount().apply(new Order("Vitor"), new BigDecimal("60.00"));

        assertEquals(new BigDecimal("57.0000"), total);
    }

    @Test
    void descontoPorExpressaoDeveAplicarCampanha() {
        BigDecimal total = new ExpressionDiscount(new CustomerExpression("Vitor"), new BigDecimal("7.00"))
                .apply(new Order("Vitor"), new BigDecimal("20.00"));

        assertEquals(new BigDecimal("13.00"), total);
    }

    @Test
    void descontoDeCupomDeveAplicarCupomValido() {
        Order order = TestFixtures.orderWith(TestFixtures.item("Burger", "30.00"));

        order.applyCoupon(TestFixtures.coupon(true, TestFixtures.TODAY.plusDays(1), "20.00"));

        assertEquals(new BigDecimal("25.00"), new CouponDiscount(TestFixtures.couponValidators()).apply(order, order.total()));
    }
}
