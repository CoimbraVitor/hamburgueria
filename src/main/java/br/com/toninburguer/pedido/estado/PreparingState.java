package br.com.toninburguer.pedido.estado;

import br.com.toninburguer.pedido.Order;

public class PreparingState implements OrderState {
    @Override
    public String name() {
        return "preparando";
    }

    @Override
    public void prepare(Order order) {
        throw new IllegalStateException("Pedido ja esta em preparo");
    }

    @Override
    public void ready(Order order) {
        order.setState(new ReadyState());
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Pedido em preparo ainda nao pode ser entregue");
    }
}
