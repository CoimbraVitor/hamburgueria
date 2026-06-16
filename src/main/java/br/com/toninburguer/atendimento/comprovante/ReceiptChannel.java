package br.com.toninburguer.atendimento.comprovante;

import br.com.toninburguer.atendimento.CheckoutReceipt;

public interface ReceiptChannel {
    String send(CheckoutReceipt receipt, String message);
}
