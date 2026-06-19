package br.com.toninburguer;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.adicional.CrispyBacon;
import br.com.toninburguer.cardapio.adicional.ExtraCheese;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BurgerDecoratorTest {
    @Test
    void baconCrocanteDeveAlterarPreco() {
        MenuItem item = new CrispyBacon(TestFixtures.item("Burger", "10.00"));

        BigDecimal price = item.price();

        assertEquals(new BigDecimal("14.00"), price);
    }

    @Test
    void queijoExtraDeveAlterarPreco() {
        MenuItem item = new ExtraCheese(TestFixtures.item("Burger", "10.00"));

        BigDecimal price = item.price();

        assertEquals(new BigDecimal("13.50"), price);
    }

    @Test
    void baconCrocanteDeveAlterarNome() {
        MenuItem item = new CrispyBacon(TestFixtures.item("Burger", "10.00"));

        String name = item.name();

        assertEquals("Burger com bacon crocante", name);
    }
}
