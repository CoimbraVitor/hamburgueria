package br.com.toninburguer.cozinha.mediador;

import br.com.toninburguer.pedido.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KitchenCoordinator implements KitchenMediator {
    private final List<String> ticket = new ArrayList<>();
    private final KitchenStation grill = new GrillStation(this);
    private final KitchenStation fryer = new FryerStation(this);
    private final KitchenStation beverage = new BeverageStation(this);

    public List<String> coordinate(Order order) {
        ticket.clear();
        order.prepare();
        grill.prepare(order);
        fryer.prepare(order);
        beverage.prepare(order);
        order.ready();
        return Collections.unmodifiableList(new ArrayList<>(ticket));
    }

    @Override
    public void stationFinished(String station, Order order) {
        ticket.add(station + ":" + order.customer());
    }
}
