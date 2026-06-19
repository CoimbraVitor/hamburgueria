package br.com.toninburguer.pedido;

import br.com.toninburguer.cardapio.MenuItem;
import br.com.toninburguer.cardapio.visitor.MenuItemVisitor;
import br.com.toninburguer.promocao.Coupon;
import br.com.toninburguer.pedido.historico.OrderSnapshot;
import br.com.toninburguer.atendimento.notificacao.OrderObserver;
import br.com.toninburguer.pedido.estado.CreatedState;
import br.com.toninburguer.pedido.estado.OrderState;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Order implements Iterable<MenuItem> {
    private final String customer;
    private final List<MenuItem> items = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private OrderState state = new CreatedState();
    private Coupon coupon;

    public Order(String customer) {
        this.customer = customer;
    }

    public String customer() {
        return customer;
    }

    public List<MenuItem> items() {
        return Collections.unmodifiableList(items);
    }

    public void addItem(MenuItem item) {
        items.add(item);
        notifyObservers("item-added:" + item.name());
    }

    public void removeItem(String itemName) {
        items.removeIf(item -> item.name().equals(itemName));
        notifyObservers("item-removed:" + itemName);
    }

    public BigDecimal total() {
        return items.stream().map(MenuItem::price).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void applyCoupon(Coupon coupon) {
        if (this.coupon != null) {
            throw new IllegalStateException("Pedido ja possui cupom aplicado");
        }
        this.coupon = coupon;
        notifyObservers("coupon-applied:" + coupon.code());
    }

    public Optional<Coupon> coupon() {
        return Optional.ofNullable(coupon);
    }

    public String status() {
        return state.name();
    }

    public void setState(OrderState state) {
        this.state = state;
        notifyObservers("state:" + state.name());
    }

    public void prepare() {
        state.prepare(this);
    }

    public void ready() {
        state.ready(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void attach(OrderObserver observer) {
        observers.add(observer);
    }

    public void detach(OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String event) {
        observers.forEach(observer -> observer.update(this, event));
    }

    public OrderSnapshot save() {
        return new OrderSnapshot(customer, itemNames(), state.name());
    }

    public void restore(OrderSnapshot snapshot) {
        items.clear();
        snapshot.itemNames().forEach(name -> items.add(new RestoredMenuItem(name)));
        notifyObservers("restored:" + snapshot.status());
    }

    public List<String> itemNames() {
        return items.stream().map(MenuItem::name).collect(Collectors.toList());
    }

    @Override
    public Iterator<MenuItem> iterator() {
        return items().iterator();
    }

    private static class RestoredMenuItem implements MenuItem {
        private final String name;

        private RestoredMenuItem(String name) {
            this.name = name;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public BigDecimal price() {
            return BigDecimal.ZERO;
        }

        @Override
        public void accept(MenuItemVisitor visitor) {
            // O rascunho restaurado preserva apenas o nome do item.
        }
    }
}
