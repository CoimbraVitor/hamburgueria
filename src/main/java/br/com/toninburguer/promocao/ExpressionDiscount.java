package br.com.toninburguer.promocao;

import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.promocao.interpretador.PromotionExpression;

import java.math.BigDecimal;

public class ExpressionDiscount extends DiscountPolicy {
    private final PromotionExpression expression;
    private final BigDecimal amount;

    public ExpressionDiscount(PromotionExpression expression, BigDecimal amount) {
        this.expression = expression;
        this.amount = amount;
    }

    @Override
    protected BigDecimal applyDiscount(Order order, BigDecimal total) {
        if (expression.interpret(order)) {
            return total.subtract(amount);
        }
        return total;
    }
}
