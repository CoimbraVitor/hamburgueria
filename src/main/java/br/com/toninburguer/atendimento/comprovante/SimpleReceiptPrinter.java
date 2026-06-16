package br.com.toninburguer.atendimento.comprovante;

import br.com.toninburguer.atendimento.CheckoutReceipt;

public class SimpleReceiptPrinter extends ReceiptPrinter {
    public SimpleReceiptPrinter(ReceiptChannel channel) {
        super(channel);
    }

    @Override
    protected String format(CheckoutReceipt receipt) {
        return receipt.customer() + ":" + receipt.paidTotal();
    }
}
