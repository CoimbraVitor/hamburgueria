package br.com.toninburguer;

import br.com.toninburguer.cozinha.ClassicMealPreparation;
import br.com.toninburguer.pedido.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PreparationTemplateMethodTest {
    @Test
    void preparoClassicoDeveComecarAquecendoChapa() {
        String step = new ClassicMealPreparation().prepare(new Order("Vitor")).get(0);

        assertEquals("aquecer chapa", step);
    }

    @Test
    void preparoClassicoDeveEspecializarAcompanhamento() {
        String step = new ClassicMealPreparation().prepare(new Order("Vitor")).get(2);

        assertEquals("fritar batata", step);
    }

    @Test
    void preparoClassicoDeveFinalizarComEmbalagem() {
        String step = new ClassicMealPreparation().prepare(new Order("Vitor")).get(3);

        assertEquals("embalar:Vitor", step);
    }
}
