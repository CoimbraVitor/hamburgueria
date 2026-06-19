package br.com.toninburguer;

import br.com.toninburguer.atendimento.CheckoutReceipt;
import br.com.toninburguer.atendimento.comprovante.CounterReceiptChannel;
import br.com.toninburguer.atendimento.comprovante.ReceiptChannel;
import br.com.toninburguer.atendimento.comprovante.SimpleReceiptPrinter;
import br.com.toninburguer.atendimento.comprovante.WhatsappReceiptChannel;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiptBridgeTest {
    @Test
    void impressoraDeveDelegarMensagemFormatadaParaCanal() {
        String output = new SimpleReceiptPrinter(new FakeChannel()).print(receipt());

        assertEquals("fake:Vitor:28.00", output);
    }

    @Test
    void canalBalcaoDeveEnviarComPrefixoCorreto() {
        String output = new CounterReceiptChannel().send(receipt(), "Vitor:28.00");

        assertEquals("balcao:Vitor:28.00", output);
    }

    @Test
    void canalWhatsappDeveEnviarComPrefixoCorreto() {
        String output = new WhatsappReceiptChannel().send(receipt(), "Vitor:28.00");

        assertEquals("whatsapp:Vitor:28.00", output);
    }

    private CheckoutReceipt receipt() {
        return new CheckoutReceipt("Vitor", new BigDecimal("33.00"), new BigDecimal("28.00"), "pix");
    }

    private static class FakeChannel implements ReceiptChannel {
        @Override
        public String send(CheckoutReceipt receipt, String message) {
            return "fake:" + message;
        }
    }
}
