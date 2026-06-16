package br.com.toninburguer.promocao.interpretador;

import br.com.toninburguer.pedido.Order;

public class AndExpression implements PromotionExpression {
    private final PromotionExpression left;
    private final PromotionExpression right;

    public AndExpression(PromotionExpression left, PromotionExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Order order) {
        return left.interpret(order) && right.interpret(order);
    }
}
