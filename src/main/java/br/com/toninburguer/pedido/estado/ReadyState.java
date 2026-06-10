package br.com.toninburguer.pedido.estado;

import br.com.toninburguer.pedido.Order;

public class ReadyState implements OrderState {
    @Override
    public String name() {
        return "pronto";
    }

    @Override
    public void prepare(Order order) {
        throw new IllegalStateException("Pedido pronto nao volta para preparo");
    }

    @Override
    public void ready(Order order) {
        throw new IllegalStateException("Pedido ja esta pronto");
    }

    @Override
    public void deliver(Order order) {
        order.setState(new DeliveredState());
    }
}
