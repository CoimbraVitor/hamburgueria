package br.com.toninburguer.cozinha.mediador;

import br.com.toninburguer.pedido.Order;

public abstract class KitchenStation {
    private final KitchenMediator mediator;

    protected KitchenStation(KitchenMediator mediator) {
        this.mediator = mediator;
    }

    public void prepare(Order order) {
        mediator.stationFinished(name(), order);
    }

    protected abstract String name();
}
