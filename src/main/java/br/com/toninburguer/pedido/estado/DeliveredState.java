package br.com.toninburguer.pedido.estado;

import br.com.toninburguer.pedido.Order;

public class DeliveredState implements OrderState {
    @Override
    public String name() {
        return "entregue";
    }

    @Override
    public void prepare(Order order) {
        throw new IllegalStateException("Pedido entregue nao volta para preparo");
    }

    @Override
    public void ready(Order order) {
        throw new IllegalStateException("Pedido entregue nao volta para pronto");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Pedido ja foi entregue");
    }
}
