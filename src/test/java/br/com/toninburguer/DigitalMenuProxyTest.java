package br.com.toninburguer;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.loja.catalogo.DigitalMenuProxy;
import br.com.toninburguer.loja.catalogo.MenuCatalog;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DigitalMenuProxyTest {
    @Test
    void proxyDeveOcultarCardapioComLojaFechada() {
        DigitalMenuProxy proxy = new DigitalMenuProxy(new FixedCatalog());

        int size = proxy.menu().size();

        assertEquals(0, size);
    }

    @Test
    void proxyDeveExporCardapioComLojaAberta() {
        DigitalMenuProxy proxy = new DigitalMenuProxy(new FixedCatalog());

        proxy.openStore();

        assertEquals(1, proxy.menu().size());
    }

    private static class FixedCatalog implements MenuCatalog {
        @Override
        public List<MenuItem> menu() {
            return Collections.singletonList(TestFixtures.item("Burger", "10.00"));
        }

        @Override
        public Iterator<MenuItem> iterator() {
            return menu().iterator();
        }
    }
}
