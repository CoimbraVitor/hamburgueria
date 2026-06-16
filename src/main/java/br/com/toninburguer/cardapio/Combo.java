package br.com.toninburguer.cardapio;

import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class Combo implements MenuItem, Iterable<MenuItem> {
    private final String name;
    private final List<MenuItem> items = new ArrayList<>();

    public Combo(String name) {
        this.name = name;
    }

    public Combo add(MenuItem item) {
        items.add(item);
        return this;
    }

    public List<MenuItem> items() {
        return Collections.unmodifiableList(items);
    }

    public String description() {
        return items.stream().map(MenuItem::name).collect(Collectors.joining(", "));
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public BigDecimal price() {
        return items.stream().map(MenuItem::price).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public Iterator<MenuItem> iterator() {
        return items().iterator();
    }

    @Override
    public void accept(MenuItemVisitor visitor) {
        visitor.visitCombo(this);
        items.forEach(item -> item.accept(visitor));
    }
}
