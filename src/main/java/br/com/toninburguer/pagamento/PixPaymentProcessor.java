package br.com.toninburguer.pagamento;

import java.math.BigDecimal;

public class PixPaymentProcessor implements PaymentProcessor {
    @Override
    public String pay(String customer, BigDecimal amount) {
        return "pix-approved:" + customer + ":" + amount.toPlainString();
    }
}
