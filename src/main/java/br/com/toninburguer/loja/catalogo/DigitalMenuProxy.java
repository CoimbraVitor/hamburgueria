package br.com.toninburguer.loja.catalogo;

import br.com.toninburguer.cardapio.MenuItem;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class DigitalMenuProxy implements MenuCatalog {
    private final MenuCatalog catalog;
    private boolean open;

    public DigitalMenuProxy(MenuCatalog catalog) {
        this.catalog = catalog;
    }

    public void openStore() {
        open = true;
    }

    public void closeStore() {
        open = false;
    }

    @Override
    public List<MenuItem> menu() {
        if (!open) {
            return Collections.emptyList();
        }
        return catalog.menu();
    }

    @Override
    public Iterator<MenuItem> iterator() {
        return menu().iterator();
    }
}
