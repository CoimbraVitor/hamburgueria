package br.com.toninburguer.atendimento;

import java.math.BigDecimal;

public class CheckoutReceipt {
    private final String customer;
    private final BigDecimal originalTotal;
    private final BigDecimal paidTotal;
    private final String paymentCode;

    public CheckoutReceipt(String customer, BigDecimal originalTotal, BigDecimal paidTotal, String paymentCode) {
        this.customer = customer;
        this.originalTotal = originalTotal;
        this.paidTotal = paidTotal;
        this.paymentCode = paymentCode;
    }

    public String customer() {
        return customer;
    }

    public BigDecimal originalTotal() {
        return originalTotal;
    }

    public BigDecimal paidTotal() {
        return paidTotal;
    }

    public String paymentCode() {
        return paymentCode;
    }
}
