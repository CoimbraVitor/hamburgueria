package br.com.toninburguer;

import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.adicional.CrispyBacon;
import br.com.toninburguer.cardapio.adicional.ExtraCheese;
import br.com.toninburguer.cardapio.catalogo.IngredientCatalog;
import br.com.toninburguer.cardapio.montagem.BurgerBuilder;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.cardapio.montagem.GourmetComboFactory;
import br.com.toninburguer.loja.ToninBurguer;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class CardapioDaHamburgueriaTest {
    @Test
    void cadastrarCardapioDaToninBurguerComCombosClassicoEGourmet() {
        ToninBurguer loja = ToninBurguer.getInstance();
        loja.clearMenu();

        Combo classic = new ClassicComboFactory().createCombo("Combo Tonin Burguer Classico");
        Combo gourmet = new GourmetComboFactory().createCombo("Combo Tonin Burguer Gourmet");
        loja.addToMenu(classic);
        loja.addToMenu(gourmet);

        int totalItensCardapio = 0;
        for (MenuItem item : loja) {
            totalItensCardapio++;
        }

        int totalItensCombo = 0;
        for (MenuItem item : classic) {
            totalItensCombo++;
        }

        assertSame(loja, ToninBurguer.getInstance());
        assertEquals(2, totalItensCardapio);
        assertEquals(3, totalItensCombo);
        assertEquals("Tonin Classico, Batata pequena, Refrigerante lata", classic.description());
        assertEquals(new BigDecimal("33.00"), classic.price());
        assertEquals(new BigDecimal("49.50"), gourmet.price());
    }

    @Test
    void montarBurgerPersonalizadoComAdicionais() {
        MenuItem burger = new BurgerBuilder()
                .named("Burger do Vitor")
                .basePrice(new BigDecimal("5.00"))
                .with(IngredientCatalog.bread())
                .with(IngredientCatalog.burgerMeat())
                .with(IngredientCatalog.bacon())
                .build();

        MenuItem personalizado = new CrispyBacon(new ExtraCheese(burger));

        assertEquals("Burger do Vitor com queijo extra com bacon crocante", personalizado.name());
        assertEquals(new BigDecimal("26.50"), personalizado.price());
    }
}
