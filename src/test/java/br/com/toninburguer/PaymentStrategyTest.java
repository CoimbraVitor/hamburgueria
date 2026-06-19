package br.com.toninburguer;

import br.com.toninburguer.pagamento.CashPaymentProcessor;
import br.com.toninburguer.pagamento.LegacyCardMachine;
import br.com.toninburguer.pagamento.LegacyCardPaymentProcessor;
import br.com.toninburguer.pagamento.PaymentProcessor;
import br.com.toninburguer.pagamento.PixPaymentProcessor;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PaymentStrategyTest {
    @Test
    void pixDeveProcessarPagamento() {
        PaymentProcessor processor = new PixPaymentProcessor();

        String code = processor.pay("Vitor", new BigDecimal("33.00"));

        assertEquals("pix-approved:Vitor:33.00", code);
    }

    @Test
    void dinheiroDeveProcessarPagamento() {
        PaymentProcessor processor = new CashPaymentProcessor();

        String code = processor.pay("Vitor", new BigDecimal("33.00"));

        assertEquals("cash-received:Vitor:33.00", code);
    }

    @Test
    void cartaoDeveProcessarPagamentoComoEstrategia() {
        PaymentProcessor processor = new LegacyCardPaymentProcessor(new LegacyCardMachine());

        String code = processor.pay("Vitor", new BigDecimal("33.00"));

        assertEquals("legacy-approved:Vitor:3300", code);
    }
}
