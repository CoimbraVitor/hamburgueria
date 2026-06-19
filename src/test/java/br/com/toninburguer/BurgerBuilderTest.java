package br.com.toninburguer;

import br.com.toninburguer.cardapio.Burger;
import br.com.toninburguer.cardapio.catalogo.IngredientCatalog;
import br.com.toninburguer.cardapio.montagem.BurgerBuilder;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BurgerBuilderTest {
    @Test
    void deveCriarHamburguerPersonalizadoComNome() {
        Burger burger = customBurger();

        assertEquals("Burger do Vitor", burger.name());
    }

    @Test
    void deveManterPrecoCalculadoComIngredientes() {
        Burger burger = customBurger();

        assertEquals(new BigDecimal("15.00"), burger.price());
    }

    @Test
    void deveManterIngredientesDefinidosNoBuilder() {
        Burger burger = customBurger();

        assertEquals(2, burger.ingredients().size());
    }

    private Burger customBurger() {
        return new BurgerBuilder()
                .named("Burger do Vitor")
                .basePrice(new BigDecimal("5.00"))
                .with(IngredientCatalog.bread())
                .with(IngredientCatalog.burgerMeat())
                .build();
    }
}
