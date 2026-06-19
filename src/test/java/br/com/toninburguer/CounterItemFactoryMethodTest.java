package br.com.toninburguer;

import br.com.toninburguer.cardapio.balcao.ClassicBurgerCreator;
import br.com.toninburguer.cardapio.balcao.SideCreator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CounterItemFactoryMethodTest {
    @Test
    void criadorDeBurgerDevePrepararBurgerClassico() {
        String name = new ClassicBurgerCreator().prepareForCounter().name();

        assertEquals("Tonin Classico", name);
    }

    @Test
    void criadorDeAcompanhamentoDevePrepararBatata() {
        String name = new SideCreator().prepareForCounter().name();

        assertEquals("Batata pequena", name);
    }
}
