package br.com.toninburguer;

import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.cozinha.ClassicMealPreparation;
import br.com.toninburguer.cozinha.KitchenScreen;
import br.com.toninburguer.cozinha.mediador.KitchenCoordinator;
import br.com.toninburguer.entrega.DeliveryCalculator;
import br.com.toninburguer.entrega.NeighborhoodDeliveryMode;
import br.com.toninburguer.entrega.PickupMode;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pedido.historico.OrderDraftHistory;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OperacaoDaHamburgueriaTest {
    @Test
    void cozinhaPreparaPedidoEAtualizaTelaAteEntrega() {
        Order order = new Order("Marco Antonio");
        KitchenScreen screen = new KitchenScreen();
        // Observer: a tela da cozinha recebe eventos do pedido.
        order.attach(screen);

        // State: cada chamada muda ou valida o estado atual do pedido.
        order.prepare();
        order.ready();
        order.deliver();

        assertEquals("entregue", order.status());
        assertEquals("cozinha:Marco Antonio:state:preparando", screen.events().get(0));
        assertEquals("cozinha:Marco Antonio:state:pronto", screen.events().get(1));
        assertEquals("cozinha:Marco Antonio:state:entregue", screen.events().get(2));
    }

    @Test
    void cozinhaSeguePreparoPadraoEClienteEscolheEntrega() {
        Order order = new Order("Vitor");
        // Template Method: o preparo segue uma sequencia fixa definida pela classe base.
        List<String> steps = new ClassicMealPreparation().prepare(order);
        // Strategy: a taxa muda conforme a modalidade de retirada ou entrega.
        DeliveryCalculator calculator = new DeliveryCalculator(new PickupMode());

        assertEquals("aquecer chapa", steps.get(0));
        assertEquals("montar hamburguer", steps.get(1));
        assertEquals("fritar batata", steps.get(2));
        assertEquals(BigDecimal.ZERO, calculator.fee(order));

        calculator.setMode(new NeighborhoodDeliveryMode(new BigDecimal("4")));
        assertEquals(new BigDecimal("10.00"), calculator.fee(order));
    }

    @Test
    void atendimentoRestauraRascunhoDoPedido() {
        Order order = new Order("Marco Antonio");
        order.addItem(new ClassicComboFactory().createBurger());
        // Memento: salva um rascunho para restaurar o pedido depois.
        OrderDraftHistory drafts = new OrderDraftHistory();
        drafts.push(order.save());

        order.addItem(new ClassicComboFactory().createDrink());
        order.restore(drafts.pop());

        assertEquals(1, order.itemNames().size());
        assertEquals("Tonin Classico", order.itemNames().get(0));
    }

    @Test
    void coordenadorDaCozinhaOrganizaEstacoesDoPedido() {
        Order order = new Order("Vitor");
        // Mediator: o coordenador organiza a comunicacao entre as estacoes da cozinha.
        // State: a coordenacao tambem avanca o pedido para preparo e pronto.
        KitchenCoordinator coordinator = new KitchenCoordinator();

        List<String> ticket = coordinator.coordinate(order);

        assertEquals("pronto", order.status());
        assertEquals("chapa:Vitor", ticket.get(0));
        assertEquals("fritadeira:Vitor", ticket.get(1));
        assertEquals("bebidas:Vitor", ticket.get(2));
    }
}
