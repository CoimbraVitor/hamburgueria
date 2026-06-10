package br.com.toninburguer.pagamento;

import java.math.BigDecimal;

public interface PaymentProcessor {
    String pay(String customer, BigDecimal amount);
}
