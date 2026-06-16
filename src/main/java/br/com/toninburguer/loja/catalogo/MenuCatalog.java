package br.com.toninburguer.loja.catalogo;

import br.com.toninburguer.cardapio.MenuItem;

import java.util.List;

public interface MenuCatalog extends Iterable<MenuItem> {
    List<MenuItem> menu();
}
