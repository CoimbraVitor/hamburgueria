package br.com.toninburguer;

import br.com.toninburguer.pedido.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderStateTest {
    @Test
    void pedidoCriadoDeveAvancarParaPreparando() {
        Order order = new Order("Vitor");

        order.prepare();

        assertEquals("preparando", order.status());
    }

    @Test
    void pedidoEmPreparoDeveAvancarParaPronto() {
        Order order = preparingOrder();

        order.ready();

        assertEquals("pronto", order.status());
    }

    @Test
    void pedidoProntoDeveAvancarParaEntregue() {
        Order order = readyOrder();

        order.deliver();

        assertEquals("entregue", order.status());
    }

    @Test
    void pedidoCriadoNaoDeveSerMarcadoComoPronto() {
        String message = messageFromReady(new Order("Vitor"));

        assertEquals("Pedido criado ainda nao esta em preparo", message);
    }

    private Order preparingOrder() {
        Order order = new Order("Vitor");
        order.prepare();
        return order;
    }

    private Order readyOrder() {
        Order order = preparingOrder();
        order.ready();
        return order;
    }

    private String messageFromReady(Order order) {
        try {
            order.ready();
            return "";
        } catch (IllegalStateException exception) {
            return exception.getMessage();
        }
    }
}
