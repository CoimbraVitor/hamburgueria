package br.com.toninburguer.entrega;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class PickupMode implements DeliveryMode {
    @Override
    public BigDecimal calculate(Order order) {
        return BigDecimal.ZERO;
    }

    @Override
    public String description() {
        return "retirada";
    }
}
