package br.com.toninburguer;

import br.com.toninburguer.cardapio.Combo;
import br.com.toninburguer.cardapio.Drink;
import br.com.toninburguer.cardapio.adicional.ExtraCheese;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;
import br.com.toninburguer.cardapio.visitor.MenuAuditVisitor;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MenuAuditVisitorTest {
    @Test
    void visitorDeveContarBebidaVisitada() {
        MenuAuditVisitor audit = new MenuAuditVisitor();

        new Drink("Refrigerante", new BigDecimal("6.00")).accept(audit);

        assertEquals(1, audit.drinks());
    }

    @Test
    void visitorDeveContarComboVisitado() {
        MenuAuditVisitor audit = new MenuAuditVisitor();

        new Combo("Combo").accept(audit);

        assertEquals(1, audit.combos());
    }

    @Test
    void visitorDeveSomarPrecoDeAdicional() {
        MenuAuditVisitor audit = new MenuAuditVisitor();

        new ExtraCheese(new ClassicComboFactory().createBurger()).accept(audit);

        assertEquals(new BigDecimal("22.50"), audit.total());
    }
}
