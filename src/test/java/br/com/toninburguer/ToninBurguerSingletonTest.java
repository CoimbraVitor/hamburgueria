package br.com.toninburguer;

import br.com.toninburguer.loja.ToninBurguer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ToninBurguerSingletonTest {
    @Test
    void deveRetornarMesmaInstanciaDaLoja() {
        boolean sameInstance = ToninBurguer.getInstance() == ToninBurguer.getInstance();

        assertEquals(true, sameInstance);
    }
}
