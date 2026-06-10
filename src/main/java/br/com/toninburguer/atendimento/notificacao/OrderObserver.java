package br.com.toninburguer.atendimento.notificacao;

import br.com.toninburguer.pedido.Order;

public interface OrderObserver {
    void update(Order order, String event);
}
