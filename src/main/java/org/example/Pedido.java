package org.example;

import java.util.List;

public class Pedido {
    List<ItemPedido> itens;
    Cupom cupom;
    String regiao; // "NORMAL" ou "INTERIOR"

    Pedido(List<ItemPedido> itens, Cupom cupom, String regiao) {
        this.itens = itens;
        this.cupom = cupom;
        this.regiao = regiao;
    }

    double calcularTotal() {
        double subtotal = itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();

        // imposto (somente eletrônicos)
        double imposto = itens.stream()
                .filter(i -> i.produto.categoria.equalsIgnoreCase("ELETRONICO"))
                .mapToDouble(i -> i.getSubtotal() * 0.18)
                .sum();

        // desconto
        double desconto = (cupom != null) ? cupom.aplicarDesconto(subtotal) : 0;

        // frete
        double frete = (subtotal >= 200) ? 0 : (regiao.equals("INTERIOR") ? 30 : 20);

        // cashback
        double cashback = (cupom == null) ? subtotal * 0.01 : 0;

        double total = subtotal + imposto + frete - desconto - cashback;

        if (total < 10) throw new RuntimeException("Total final deve ser >= 10");

        return total;
    }
}
