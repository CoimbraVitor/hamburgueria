package br.com.toninburguer;

import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.loja.ToninBurguer;
import br.com.toninburguer.pedido.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MenuIteratorTest {
    @Test
    void comboDevePermitirPercorrerPrimeiroItem() {
        Combo combo = new Combo("Combo").add(TestFixtures.item("Burger", "10.00"));

        String name = combo.iterator().next().name();

        assertEquals("Burger", name);
    }

    @Test
    void pedidoDevePermitirPercorrerPrimeiroItem() {
        Order order = TestFixtures.orderWith(TestFixtures.item("Burger", "10.00"));

        String name = order.iterator().next().name();

        assertEquals("Burger", name);
    }

    @Test
    void lojaDevePermitirPercorrerPrimeiroItem() {
        ToninBurguer loja = ToninBurguer.getInstance();

        loja.clearMenu();
        loja.addToMenu(TestFixtures.item("Burger", "10.00"));

        assertEquals("Burger", loja.iterator().next().name());
    }
}
