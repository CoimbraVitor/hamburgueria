package br.com.toninburguer.pedido.historico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderSnapshot {
    private final String customer;
    private final List<String> itemNames;
    private final String status;

    public OrderSnapshot(String customer, List<String> itemNames, String status) {
        this.customer = customer;
        this.itemNames = new ArrayList<>(itemNames);
        this.status = status;
    }

    public String customer() {
        return customer;
    }

    public List<String> itemNames() {
        return Collections.unmodifiableList(itemNames);
    }

    public String status() {
        return status;
    }
}
