package br.com.toninburguer.cozinha.mediador;

public class GrillStation extends KitchenStation {
    public GrillStation(KitchenMediator mediator) {
        super(mediator);
    }

    @Override
    protected String name() {
        return "chapa";
    }
}
