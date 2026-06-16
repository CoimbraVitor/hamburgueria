package br.com.toninburguer.cozinha.mediador;

public class FryerStation extends KitchenStation {
    public FryerStation(KitchenMediator mediator) {
        super(mediator);
    }

    @Override
    protected String name() {
        return "fritadeira";
    }
}
