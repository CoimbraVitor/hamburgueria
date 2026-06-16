package br.com.toninburguer.promocao.interpretador;

import br.com.toninburguer.pedido.Order;

public class CustomerExpression implements PromotionExpression {
    private final String customer;

    public CustomerExpression(String customer) {
        this.customer = customer;
    }

    @Override
    public boolean interpret(Order order) {
        return customer.equals(order.customer());
    }
}
