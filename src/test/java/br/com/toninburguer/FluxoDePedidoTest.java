package br.com.toninburguer;

import br.com.toninburguer.atendimento.CheckoutFacade;
import br.com.toninburguer.atendimento.CheckoutReceipt;
import br.com.toninburguer.atendimento.notificacao.CustomerNotifier;
import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.pagamento.LegacyCardMachine;
import br.com.toninburguer.pagamento.LegacyCardPaymentProcessor;
import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pedido.edicao.AddItemCommand;
import br.com.toninburguer.pedido.edicao.OrderEditor;
import br.com.toninburguer.promocao.CouponDiscount;
import br.com.toninburguer.promocao.LoyaltyDiscount;
import br.com.toninburguer.promocao.StudentDiscount;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FluxoDePedidoTest {
    @Test
    void vitorRealizaPedidoComCupomEPagamentoNaMaquininha() {
        Order order = new Order("Vitor");
        CustomerNotifier notifier = new CustomerNotifier();
        order.attach(notifier);

        OrderEditor editor = new OrderEditor();
        editor.run(new AddItemCommand(order, new ClassicComboFactory().createCombo("Combo Tonin Burguer")));
        int itensPedido = 0;
        for (MenuItem item : order) {
            itensPedido++;
        }

        StudentDiscount discounts = new StudentDiscount();
        discounts.linkWith(new CouponDiscount("Vitor")).linkWith(new LoyaltyDiscount());
        CheckoutFacade checkout = new CheckoutFacade(discounts, new LegacyCardPaymentProcessor(new LegacyCardMachine()));

        CheckoutReceipt receipt = checkout.checkout(order);

        assertEquals(1, itensPedido);
        assertEquals(new BigDecimal("33.00"), receipt.originalTotal());
        assertEquals(new BigDecimal("24.7000"), receipt.paidTotal());
        assertEquals("legacy-approved:Vitor:2470", receipt.paymentCode());
        assertEquals("Vitor:item-added:Combo Tonin Burguer", notifier.notifications().get(0));
    }

    @Test
    void marcoAntonioRemoveItemAntesDeFecharPedido() {
        Order order = new Order("Marco Antonio");
        OrderEditor editor = new OrderEditor();

        editor.run(new AddItemCommand(order, new ClassicComboFactory().createBurger()));
        assertEquals(1, order.items().size());

        editor.undoLast();
        assertEquals(0, order.items().size());
    }
}
