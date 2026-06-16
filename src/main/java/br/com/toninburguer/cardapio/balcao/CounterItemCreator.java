package br.com.toninburguer.cardapio.balcao;

import br.com.toninburguer.cardapio.MenuItem;

public abstract class CounterItemCreator {
    public MenuItem prepareForCounter() {
        return createItem();
    }

    protected abstract MenuItem createItem();
}
