package br.com.toninburguer;

import br.com.toninburguer.atendimento.CheckoutFacade;
import br.com.toninburguer.atendimento.CheckoutReceipt;
import br.com.toninburguer.pagamento.PaymentProcessor;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.promocao.DiscountPolicy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutFacadeTest {
    @Test
    void facadeDeveRetornarCodigoDoPagamentoDelegado() {
        CheckoutFacade facade = new CheckoutFacade(new FixedDiscount(), new FixedPayment());

        CheckoutReceipt receipt = facade.checkout(TestFixtures.orderWith(TestFixtures.item("Burger", "20.00")));

        assertEquals("paid:17.00", receipt.paymentCode());
    }

    @Test
    void facadeDeveRegistrarTotalOriginal() {
        CheckoutFacade facade = new CheckoutFacade(new FixedDiscount(), new FixedPayment());

        CheckoutReceipt receipt = facade.checkout(TestFixtures.orderWith(TestFixtures.item("Burger", "20.00")));

        assertEquals(new BigDecimal("20.00"), receipt.originalTotal());
    }

    private static class FixedDiscount extends DiscountPolicy {
        @Override
        protected BigDecimal applyDiscount(Order order, BigDecimal total) {
            return total.subtract(new BigDecimal("3.00"));
        }
    }

    private static class FixedPayment implements PaymentProcessor {
        @Override
        public String pay(String customer, BigDecimal amount) {
            return "paid:" + amount.toPlainString();
        }
    }
}
