package br.com.toninburguer;

import br.com.toninburguer.pagamento.LegacyCardMachine;
import br.com.toninburguer.pagamento.LegacyCardPaymentProcessor;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CardPaymentAdapterTest {
    @Test
    void deveConverterReaisParaCentavosNaMaquininhaLegada() {
        LegacyCardPaymentProcessor adapter = new LegacyCardPaymentProcessor(new LegacyCardMachine());

        String code = adapter.pay("Marco", new BigDecimal("10.25"));

        assertEquals("legacy-approved:Marco:1025", code);
    }
}
