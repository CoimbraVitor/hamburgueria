package br.com.toninburguer;

import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.promocao.interpretador.AndExpression;
import br.com.toninburguer.promocao.interpretador.CustomerExpression;
import br.com.toninburguer.promocao.interpretador.MinimumTotalExpression;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PromotionInterpreterTest {
    @Test
    void expressaoDeClienteDeveAceitarClienteEsperado() {
        boolean accepted = new CustomerExpression("Vitor").interpret(new Order("Vitor"));

        assertEquals(true, accepted);
    }

    @Test
    void expressaoDeValorMinimoDeveAceitarPedidoSuficiente() {
        Order order = TestFixtures.orderWith(TestFixtures.item("Burger", "20.00"));

        boolean accepted = new MinimumTotalExpression(new BigDecimal("10.00")).interpret(order);

        assertEquals(true, accepted);
    }

    @Test
    void expressaoCompostaDeveCombinarRegras() {
        Order order = TestFixtures.orderWith(TestFixtures.item("Burger", "20.00"));
        AndExpression expression = new AndExpression(new CustomerExpression("Vitor"), new MinimumTotalExpression(new BigDecimal("10.00")));

        boolean accepted = expression.interpret(order);

        assertEquals(true, accepted);
    }
}
