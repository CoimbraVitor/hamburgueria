package br.com.toninburguer.promocao.interpretador;

import br.com.toninburguer.pedido.Order;

public interface PromotionExpression {
    boolean interpret(Order order);
}
