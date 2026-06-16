package br.com.toninburguer;

import br.com.toninburguer.atendimento.CheckoutFacade;
import br.com.toninburguer.atendimento.CheckoutReceipt;
import br.com.toninburguer.atendimento.comprovante.SimpleReceiptPrinter;
import br.com.toninburguer.atendimento.comprovante.WhatsappReceiptChannel;
import br.com.toninburguer.atendimento.notificacao.CustomerNotifier;
import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.pagamento.LegacyCardMachine;
import br.com.toninburguer.pagamento.LegacyCardPaymentProcessor;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pedido.edicao.AddItemCommand;
import br.com.toninburguer.pedido.edicao.OrderEditor;
import br.com.toninburguer.promocao.CouponDiscount;
import br.com.toninburguer.promocao.ExpressionDiscount;
import br.com.toninburguer.promocao.LoyaltyDiscount;
import br.com.toninburguer.promocao.StudentDiscount;
import br.com.toninburguer.promocao.interpretador.AndExpression;
import br.com.toninburguer.promocao.interpretador.CustomerExpression;
import br.com.toninburguer.promocao.interpretador.MinimumTotalExpression;
import br.com.toninburguer.pedido.favorito.FavoriteOrderPrototype;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FluxoDePedidoTest {
    @Test
    void vitorRealizaPedidoComCupomEPagamentoNaMaquininha() {
        Order order = new Order("Vitor");
        CustomerNotifier notifier = new CustomerNotifier();
        // Observer: o cliente e avisado quando o pedido recebe eventos.
        order.attach(notifier);

        OrderEditor editor = new OrderEditor();
        // Command: a inclusao do item e encapsulada como uma acao executavel.
        // Abstract Factory e Composite: a fabrica cria um combo tratado como MenuItem.
        editor.run(new AddItemCommand(order, new ClassicComboFactory().createCombo("Combo Tonin Burguer")));
        // Iterator: o pedido pode ser percorrido com for-each.
        int itensPedido = 0;
        for (MenuItem item : order) {
            itensPedido++;
        }

        // Chain of Responsibility: descontos sao aplicados em sequencia.
        StudentDiscount discounts = new StudentDiscount();
        discounts.linkWith(new CouponDiscount("Vitor")).linkWith(new LoyaltyDiscount());
        // Facade: o checkout concentra desconto, pagamento e recibo.
        // Adapter: o processador adapta a maquininha legada ao contrato PaymentProcessor.
        CheckoutFacade checkout = new CheckoutFacade(discounts, new LegacyCardPaymentProcessor(new LegacyCardMachine()));

        CheckoutReceipt receipt = checkout.checkout(order);
        // Bridge: o formato do comprovante fica separado do canal de envio.
        String comprovante = new SimpleReceiptPrinter(new WhatsappReceiptChannel()).print(receipt);

        assertEquals(1, itensPedido);
        assertEquals(new BigDecimal("33.00"), receipt.originalTotal());
        assertEquals(new BigDecimal("24.7000"), receipt.paidTotal());
        assertEquals("legacy-approved:Vitor:2470", receipt.paymentCode());
        assertEquals("whatsapp:Vitor:24.7000", comprovante);
        assertEquals("Vitor:item-added:Combo Tonin Burguer", notifier.notifications().get(0));
    }

    @Test
    void marcoAntonioRemoveItemAntesDeFecharPedido() {
        Order order = new Order("Marco Antonio");
        OrderEditor editor = new OrderEditor();

        // Command: o editor executa e desfaz a ultima alteracao do pedido.
        editor.run(new AddItemCommand(order, new ClassicComboFactory().createBurger()));
        assertEquals(1, order.items().size());

        editor.undoLast();
        assertEquals(0, order.items().size());
    }

    @Test
    void clienteRepetePedidoFavoritoEmNovoAtendimento() {
        Order pedidoFavorito = new Order("Vitor");
        pedidoFavorito.addItem(new ClassicComboFactory().createCombo("Combo favorito"));
        pedidoFavorito.addItem(new ClassicComboFactory().createSide());

        // Prototype: um pedido favorito serve de base para criar novo atendimento.
        FavoriteOrderPrototype favorito = new FavoriteOrderPrototype(pedidoFavorito);
        Order novoPedido = favorito.copyFor("Marco Antonio");

        assertEquals("Marco Antonio", novoPedido.customer());
        assertEquals(2, novoPedido.items().size());
        assertEquals(new BigDecimal("41.00"), novoPedido.total());
    }

    @Test
    void campanhaPromocionalInterpretaClienteEValorMinimoDoPedido() {
        Order order = new Order("Marco Antonio");
        order.addItem(new ClassicComboFactory().createCombo("Combo familia 1"));
        order.addItem(new ClassicComboFactory().createCombo("Combo familia 2"));

        // Interpreter: a campanha combina expressoes de cliente e valor minimo.
        // Chain of Responsibility: a campanha tambem funciona como politica de desconto.
        ExpressionDiscount campaign = new ExpressionDiscount(
                new AndExpression(
                        new CustomerExpression("Marco Antonio"),
                        new MinimumTotalExpression(new BigDecimal("60.00"))
                ),
                new BigDecimal("7.00")
        );

        assertEquals(new BigDecimal("59.00"), campaign.apply(order, order.total()));
    }
}
