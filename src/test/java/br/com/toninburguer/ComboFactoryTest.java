package br.com.toninburguer;

import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.cardapio.montagem.GourmetComboFactory;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComboFactoryTest {
    @Test
    void factoryClassicaDeveCriarBurgerClassico() {
        String name = new ClassicComboFactory().createBurger().name();

        assertEquals("Tonin Classico", name);
    }

    @Test
    void factoryGourmetDeveCriarBebidaGourmet() {
        String name = new GourmetComboFactory().createDrink().name();

        assertEquals("Suco natural", name);
    }

    @Test
    void abstractFactoryDeveCriarComboClassicoCoerente() {
        Combo combo = new ClassicComboFactory().createCombo("Combo Classico");

        assertEquals(new BigDecimal("33.00"), combo.price());
    }
}
