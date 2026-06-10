package br.com.toninburguer.pedido.estado;

import br.com.toninburguer.pedido.Order;

public interface OrderState {
    String name();

    void prepare(Order order);

    void ready(Order order);

    void deliver(Order order);
}
