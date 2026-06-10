package br.com.toninburguer.pedido.historico;

import java.util.ArrayDeque;
import java.util.Deque;

public class OrderDraftHistory {
    private final Deque<OrderSnapshot> snapshots = new ArrayDeque<>();

    public void push(OrderSnapshot snapshot) {
        snapshots.push(snapshot);
    }

    public OrderSnapshot pop() {
        return snapshots.pop();
    }

    public int size() {
        return snapshots.size();
    }
}
