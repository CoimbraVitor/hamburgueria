package br.com.toninburguer.pagamento;

import java.math.BigDecimal;

public class LegacyCardPaymentProcessor implements PaymentProcessor {
    private final LegacyCardMachine machine;

    public LegacyCardPaymentProcessor(LegacyCardMachine machine) {
        this.machine = machine;
    }

    @Override
    public String pay(String customer, BigDecimal amount) {
        return machine.chargeInCents(customer, amount.movePointRight(2).intValueExact());
    }
}
