package br.com.toninburguer.cozinha;

import br.com.toninburguer.pedido.Order;

public class ClassicMealPreparation extends MealPreparation {
    @Override
    protected void heatGrill(Order order) {
        addStep("aquecer chapa");
    }

    @Override
    protected void assembleBurger(Order order) {
        addStep("montar hamburguer");
    }

    @Override
    protected void prepareSide(Order order) {
        addStep("fritar batata");
    }
}
