package br.com.toninburguer.entrega;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class NeighborhoodDeliveryMode implements DeliveryMode {
    private final BigDecimal distanceKm;

    public NeighborhoodDeliveryMode(BigDecimal distanceKm) {
        this.distanceKm = distanceKm;
    }

    @Override
    public BigDecimal calculate(Order order) {
        return new BigDecimal("4.00").add(distanceKm.multiply(new BigDecimal("1.50")));
    }

    @Override
    public String description() {
        return "entrega bairro";
    }
}
