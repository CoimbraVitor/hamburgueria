package br.com.toninburguer.cozinha;

import br.com.toninburguer.atendimento.notificacao.OrderObserver;
import br.com.toninburguer.pedido.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class KitchenScreen implements OrderObserver, Iterable<String> {
    private final List<String> events = new ArrayList<>();

    @Override
    public void update(Order order, String event) {
        events.add("cozinha:" + order.customer() + ":" + event);
    }

    public List<String> events() {
        return Collections.unmodifiableList(events);
    }

    @Override
    public Iterator<String> iterator() {
        return events().iterator();
    }
}
