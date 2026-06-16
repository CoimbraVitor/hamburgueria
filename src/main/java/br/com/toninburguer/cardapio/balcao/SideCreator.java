package br.com.toninburguer.cardapio.balcao;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.montagem.ClassicComboFactory;

public class SideCreator extends CounterItemCreator {
    @Override
    protected MenuItem createItem() {
        return new ClassicComboFactory().createSide();
    }
}
