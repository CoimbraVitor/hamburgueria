package br.com.toninburguer.atendimento.notificacao;

import br.com.toninburguer.pedido.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class CustomerNotifier implements OrderObserver, Iterable<String> {
    private final List<String> notifications = new ArrayList<>();

    @Override
    public void update(Order order, String event) {
        notifications.add(order.customer() + ":" + event);
    }

    public List<String> notifications() {
        return Collections.unmodifiableList(notifications);
    }

    @Override
    public Iterator<String> iterator() {
        return notifications().iterator();
    }
}
