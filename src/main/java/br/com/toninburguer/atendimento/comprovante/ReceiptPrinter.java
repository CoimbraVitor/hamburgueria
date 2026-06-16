package br.com.toninburguer.atendimento.comprovante;

import br.com.toninburguer.atendimento.CheckoutReceipt;

public abstract class ReceiptPrinter {
    private final ReceiptChannel channel;

    protected ReceiptPrinter(ReceiptChannel channel) {
        this.channel = channel;
    }

    public String print(CheckoutReceipt receipt) {
        return channel.send(receipt, format(receipt));
    }

    protected abstract String format(CheckoutReceipt receipt);
}
