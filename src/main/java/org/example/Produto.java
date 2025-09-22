package org.example;

public class Produto {
    String nome;
    String categoria; // "ELETRONICO", "ROUPA", etc
    double preco;
    boolean ativo;
    int estoque;

    Produto(String nome, String categoria, double preco, boolean ativo, int estoque) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.ativo = ativo;
        this.estoque = estoque;
    }
}
