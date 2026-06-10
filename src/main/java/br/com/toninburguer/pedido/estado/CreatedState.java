package br.com.toninburguer.pedido.estado;

import br.com.toninburguer.pedido.Order;

public class CreatedState implements OrderState {
    @Override
    public String name() {
        return "criado";
    }

    @Override
    public void prepare(Order order) {
        order.setState(new PreparingState());
    }

    @Override
    public void ready(Order order) {
        throw new IllegalStateException("Pedido criado ainda nao esta em preparo");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Pedido criado ainda nao pode ser entregue");
    }
}
