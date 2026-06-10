package br.com.toninburguer.entrega;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public interface DeliveryMode {
    BigDecimal calculate(Order order);

    String description();
}
