package br.com.toninburguer;

import br.com.toninburguer.cozinha.mediador.GrillStation;
import br.com.toninburguer.cozinha.mediador.KitchenCoordinator;
import br.com.toninburguer.cozinha.mediador.KitchenMediator;
import br.com.toninburguer.pedido.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KitchenMediatorTest {
    @Test
    void coordenadorDeveRegistrarPrimeiraEstacao() {
        String station = new KitchenCoordinator().coordinate(new Order("Vitor")).get(0);

        assertEquals("chapa:Vitor", station);
    }

    @Test
    void estacaoDeveAvisarMediadorAoConcluir() {
        RecordingMediator mediator = new RecordingMediator();

        new GrillStation(mediator).prepare(new Order("Vitor"));

        assertEquals("chapa:Vitor", mediator.lastMessage);
    }

    private static class RecordingMediator implements KitchenMediator {
        private String lastMessage = "";

        @Override
        public void stationFinished(String station, Order order) {
            lastMessage = station + ":" + order.customer();
        }
    }
}
