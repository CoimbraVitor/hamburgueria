package br.com.toninburguer;

import br.com.toninburguer.pedido.Order;
import br.com.toninburguer.pedido.favorito.FavoriteOrderPrototype;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FavoriteOrderPrototypeTest {
    @Test
    void copiaDeveManterClienteInformado() {
        FavoriteOrderPrototype prototype = new FavoriteOrderPrototype(baseOrder());

        Order copy = prototype.copyFor("Marco");

        assertEquals("Marco", copy.customer());
    }

    @Test
    void copiaDeveManterPrecoDoItemOriginal() {
        FavoriteOrderPrototype prototype = new FavoriteOrderPrototype(baseOrder());

        Order copy = prototype.copyFor("Marco");

        assertEquals(new BigDecimal("10.00"), copy.total());
    }

    @Test
    void alterarOriginalNaoDeveAlterarCopia() {
        Order original = baseOrder();
        FavoriteOrderPrototype prototype = new FavoriteOrderPrototype(original);

        Order copy = prototype.copyFor("Marco");
        original.addItem(TestFixtures.item("Batata", "8.00"));

        assertEquals(1, copy.items().size());
    }

    private Order baseOrder() {
        return TestFixtures.orderWith(TestFixtures.item("Burger", "10.00"));
    }
}
