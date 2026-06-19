package br.com.toninburguer.pagamento;

import java.math.BigDecimal;

public class CashPaymentProcessor implements PaymentProcessor {
    @Override
    public String pay(String customer, BigDecimal amount) {
        return "cash-received:" + customer + ":" + amount.toPlainString();
    }
}
