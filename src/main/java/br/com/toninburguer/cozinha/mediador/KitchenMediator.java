package br.com.toninburguer.cozinha.mediador;

import br.com.toninburguer.pedido.Order;

public interface KitchenMediator {
    void stationFinished(String station, Order order);
}
