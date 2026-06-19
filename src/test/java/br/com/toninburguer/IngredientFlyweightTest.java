package br.com.toninburguer;

import br.com.toninburguer.cardapio.catalogo.IngredientCatalog;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IngredientFlyweightTest {
    @Test
    void catalogoDeveCompartilharInstanciaDePao() {
        boolean sameIngredient = IngredientCatalog.bread() == IngredientCatalog.bread();

        assertEquals(true, sameIngredient);
    }

    @Test
    void catalogoDeveManterNomeDoIngredienteCompartilhado() {
        String name = IngredientCatalog.burgerMeat().name();

        assertEquals("Carne artesanal", name);
    }
}
