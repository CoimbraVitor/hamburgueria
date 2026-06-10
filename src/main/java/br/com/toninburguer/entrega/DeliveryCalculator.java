package br.com.toninburguer.entrega;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class DeliveryCalculator {
    private DeliveryMode mode;

    public DeliveryCalculator(DeliveryMode mode) {
        this.mode = mode;
    }

    public void setMode(DeliveryMode mode) {
        this.mode = mode;
    }

    public BigDecimal fee(Order order) {
        return mode.calculate(order);
    }

    public String mode() {
        return mode.description();
    }
}
