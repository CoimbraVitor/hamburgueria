package br.com.toninburguer.promocao.interpretador;

import br.com.toninburguer.pedido.Order;

import java.math.BigDecimal;

public class MinimumTotalExpression implements PromotionExpression {
    private final BigDecimal minimum;

    public MinimumTotalExpression(BigDecimal minimum) {
        this.minimum = minimum;
    }

    @Override
    public boolean interpret(Order order) {
        return order.total().compareTo(minimum) >= 0;
    }
}
