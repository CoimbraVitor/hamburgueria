package br.com.toninburguer.loja;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.loja.catalogo.MenuCatalog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class ToninBurguer implements MenuCatalog {
    private static final ToninBurguer INSTANCE = new ToninBurguer();
    private final List<MenuItem> menu = new ArrayList<>();

    private ToninBurguer() {
    }

    public static ToninBurguer getInstance() {
        return INSTANCE;
    }

    public void addToMenu(MenuItem item) {
        menu.add(item);
    }

    public List<MenuItem> menu() {
        return Collections.unmodifiableList(menu);
    }

    public void clearMenu() {
        menu.clear();
    }

    @Override
    public Iterator<MenuItem> iterator() {
        return menu().iterator();
    }
}
