package br.com.toninburguer.pedido.edicao;

public interface OrderCommand {
    void execute();

    void undo();
}
