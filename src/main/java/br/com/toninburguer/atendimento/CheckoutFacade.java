package br.com.toninburguer.atendimento;

import br.com.toninburguer.promocao.DiscountPolicy;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pagamento.PaymentProcessor;

import java.math.BigDecimal;

public class CheckoutFacade {
    private final DiscountPolicy discounts;
    private final PaymentProcessor paymentProcessor;

    public CheckoutFacade(DiscountPolicy discounts, PaymentProcessor paymentProcessor) {
        this.discounts = discounts;
        this.paymentProcessor = paymentProcessor;
    }

    public CheckoutReceipt checkout(Order order) {
        BigDecimal total = order.total();
        BigDecimal discountedTotal = discounts.apply(order, total);
        String paymentCode = paymentProcessor.pay(order.customer(), discountedTotal);
        return new CheckoutReceipt(order.customer(), total, discountedTotal, paymentCode);
    }
}
