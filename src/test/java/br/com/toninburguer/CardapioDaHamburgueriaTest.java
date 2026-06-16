package br.com.toninburguer;

import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.Ingredient;
import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.adicional.CrispyBacon;
import br.com.toninburguer.cardapio.adicional.ExtraCheese;
import br.com.toninburguer.cardapio.balcao.ClassicBurgerCreator;
import br.com.toninburguer.cardapio.balcao.SideCreator;
import br.com.toninburguer.cardapio.catalogo.IngredientCatalog;
import br.com.toninburguer.cardapio.montagem.BurgerBuilder;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.cardapio.montagem.GourmetComboFactory;
import br.com.toninburguer.cardapio.visitor.MenuAuditVisitor;
import br.com.toninburguer.loja.ToninBurguer;
import br.com.toninburguer.loja.catalogo.DigitalMenuProxy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class CardapioDaHamburgueriaTest {
    @Test
    void cadastrarCardapioDaToninBurguerComCombosClassicoEGourmet() {
        // Singleton: a loja centraliza o cardapio em uma unica instancia.
        ToninBurguer loja = ToninBurguer.getInstance();
        loja.clearMenu();

        // Abstract Factory: cada fabrica monta uma familia completa de itens do combo.
        // Composite: o combo agrupa burger, acompanhamento e bebida como um unico MenuItem.
        Combo classic = new ClassicComboFactory().createCombo("Combo Tonin Burguer Classico");
        Combo gourmet = new GourmetComboFactory().createCombo("Combo Tonin Burguer Gourmet");
        loja.addToMenu(classic);
        loja.addToMenu(gourmet);

        // Iterator: loja e combo podem ser percorridos com for-each.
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
        // Builder: monta um burger personalizado passo a passo.
        // Flyweight: ingredientes recorrentes saem do catalogo compartilhado.
        MenuItem burger = new BurgerBuilder()
                .named("Burger do Vitor")
                .basePrice(new BigDecimal("5.00"))
                .with(IngredientCatalog.bread())
                .with(IngredientCatalog.burgerMeat())
                .with(IngredientCatalog.bacon())
                .build();

        // Decorator: adicionais envolvem o burger sem alterar sua classe original.
        MenuItem personalizado = new CrispyBacon(new ExtraCheese(burger));

        assertEquals("Burger do Vitor com queijo extra com bacon crocante", personalizado.name());
        assertEquals(new BigDecimal("26.50"), personalizado.price());
    }

    @Test
    void atendimentoDoBalcaoMontaItensAvulsosEAbreCardapioDigital() {
        ToninBurguer loja = ToninBurguer.getInstance();
        loja.clearMenu();
        // Factory Method: cada criador define qual item avulso sera preparado no balcao.
        loja.addToMenu(new ClassicBurgerCreator().prepareForCounter());
        loja.addToMenu(new SideCreator().prepareForCounter());

        // Proxy: controla a consulta ao cardapio real conforme a loja abre ou fecha.
        DigitalMenuProxy cardapioDigital = new DigitalMenuProxy(loja);
        assertEquals(0, cardapioDigital.menu().size());

        cardapioDigital.openStore();

        assertEquals(2, cardapioDigital.menu().size());
        assertEquals("Tonin Classico", cardapioDigital.menu().get(0).name());
        assertEquals(new BigDecimal("19.00"), cardapioDigital.menu().get(0).price());
    }

    @Test
    void catalogoCompartilhaIngredientesEAuditoriaPercorreCardapio() {
        // Flyweight: chamadas repetidas retornam a mesma instancia de ingrediente.
        Ingredient paoDaChapa = IngredientCatalog.bread();
        Ingredient paoDoBalcao = IngredientCatalog.bread();
        Combo combo = new ClassicComboFactory().createCombo("Combo de auditoria");
        MenuItem burgerComExtra = new CrispyBacon(new ExtraCheese(new ClassicComboFactory().createBurger()));

        // Visitor: a auditoria percorre diferentes itens sem mudar as classes do cardapio.
        MenuAuditVisitor audit = new MenuAuditVisitor();
        combo.accept(audit);
        burgerComExtra.accept(audit);

        assertSame(paoDaChapa, paoDoBalcao);
        assertEquals(2, audit.burgers());
        assertEquals(1, audit.drinks());
        assertEquals(1, audit.sides());
        assertEquals(1, audit.combos());
        assertEquals(2, audit.extras());
        assertEquals(new BigDecimal("59.50"), audit.total());
    }
}
