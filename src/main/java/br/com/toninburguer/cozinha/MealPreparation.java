package br.com.toninburguer.cozinha;

import br.com.toninburguer.pedido.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class MealPreparation {
    private final List<String> steps = new ArrayList<>();

    public final List<String> prepare(Order order) {
        steps.clear();
        heatGrill(order);
        assembleBurger(order);
        prepareSide(order);
        finish(order);
        return Collections.unmodifiableList(new ArrayList<>(steps));
    }

    protected void addStep(String step) {
        steps.add(step);
    }

    protected abstract void heatGrill(Order order);

    protected abstract void assembleBurger(Order order);

    protected abstract void prepareSide(Order order);

    protected void finish(Order order) {
        addStep("embalar:" + order.customer());
    }
}
