package br.com.toninburguer.promocao;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Coupon {
    private final String code;
    private final BigDecimal amount;
    private final boolean active;
    private final LocalDate expiresAt;
    private final BigDecimal minimumTotal;

    public Coupon(String code, BigDecimal amount, boolean active, LocalDate expiresAt, BigDecimal minimumTotal) {
        this.code = code;
        this.amount = amount;
        this.active = active;
        this.expiresAt = expiresAt;
        this.minimumTotal = minimumTotal;
    }

    public String code() {
        return code;
    }

    public BigDecimal amount() {
        return amount;
    }

    public boolean active() {
        return active;
    }

    public boolean expiredOn(LocalDate date) {
        return expiresAt.isBefore(date);
    }

    public BigDecimal minimumTotal() {
        return minimumTotal;
    }
}
