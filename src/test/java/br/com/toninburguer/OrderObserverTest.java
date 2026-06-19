package br.com.toninburguer;

import br.com.toninburguer.atendimento.notificacao.OrderObserver;
import br.com.toninburguer.pedido.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderObserverTest {
    @Test
    void observadorDeveSerNotificadoQuandoEstadoMuda() {
        RecordingObserver observer = new RecordingObserver();
        Order order = new Order("Vitor");

        order.attach(observer);
        order.prepare();

        assertEquals("Vitor:state:preparando", observer.lastEvent);
    }

    @Test
    void observadorRemovidoNaoDeveReceberEvento() {
        RecordingObserver observer = new RecordingObserver();
        Order order = new Order("Vitor");

        order.attach(observer);
        order.detach(observer);
        order.prepare();

        assertEquals(0, observer.count);
    }

    private static class RecordingObserver implements OrderObserver {
        private String lastEvent = "";
        private int count;

        @Override
        public void update(Order order, String event) {
            count++;
            lastEvent = order.customer() + ":" + event;
        }
    }
}
