package br.com.toninburguer.pedido.edicao;

import java.util.ArrayDeque;
import java.util.Deque;

public class OrderEditor {
    private final Deque<OrderCommand> history = new ArrayDeque<>();

    public void run(OrderCommand command) {
        command.execute();
        history.push(command);
    }

    public void undoLast() {
        history.pop().undo();
    }
}
