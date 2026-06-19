package br.com.toninburguer;

import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.Drink;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComboCompositeTest {
    @Test
    void itemSimplesDeveRetornarPreco() {
        Drink drink = new Drink("Refrigerante", new BigDecimal("6.00"));

        BigDecimal price = drink.price();

        assertEquals(new BigDecimal("6.00"), price);
    }

    @Test
    void comboDeveSomarPrecoDosItens() {
        Combo combo = new Combo("Combo")
                .add(TestFixtures.item("Burger", "10.00"))
                .add(TestFixtures.item("Batata", "8.00"));

        BigDecimal price = combo.price();

        assertEquals(new BigDecimal("18.00"), price);
    }

    @Test
    void comboVazioDeveRetornarZero() {
        Combo combo = new Combo("Combo vazio");

        BigDecimal price = combo.price();

        assertEquals(BigDecimal.ZERO, price);
    }
}
