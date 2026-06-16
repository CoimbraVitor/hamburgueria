package br.com.toninburguer.atendimento.comprovante;

import br.com.toninburguer.atendimento.CheckoutReceipt;

public class WhatsappReceiptChannel implements ReceiptChannel {
    @Override
    public String send(CheckoutReceipt receipt, String message) {
        return "whatsapp:" + message;
    }
}
