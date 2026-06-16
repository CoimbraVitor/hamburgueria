package br.com.toninburguer.cozinha.mediador;

public class BeverageStation extends KitchenStation {
    public BeverageStation(KitchenMediator mediator) {
        super(mediator);
    }

    @Override
    protected String name() {
        return "bebidas";
    }
}
