package org.example;

public class ItemPedido {
    Produto produto;
    int quantidade;

    ItemPedido(Produto produto, int quantidade) {
        if (!produto.ativo) throw new RuntimeException("Produto inativo!");
        if (quantidade > produto.estoque) throw new RuntimeException("Estoque insuficiente!");
        this.produto = produto;
        this.quantidade = quantidade;
    }

    double getSubtotal() {
        return produto.preco * quantidade;
    }
}
