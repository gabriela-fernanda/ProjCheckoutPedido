package org.example;

import org.junit.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class PedidoTest {
    @Test
    public void deveAplicarCupomValido() {
        Produto p1 = new Produto("Celular", "ELETRONICO", 1000, true, 10);
        ItemPedido item = new ItemPedido(p1, 1);
        Cupom cupom = new Cupom(10, 50, LocalDate.now().plusDays(1));
        Pedido pedido = new Pedido(List.of(item), cupom, "NORMAL");

        double total = pedido.calcularTotal();

        // Subtotal = 1000, imposto = 180, desconto = 50 (teto)
        assertEquals(1130, total, 0.01);
    }

    @Test
    public void deveAplicarFreteGratisAcima200() {
        Produto p1 = new Produto("Livro", "LIVRO", 210, true, 5);
        ItemPedido item = new ItemPedido(p1, 1);
        Pedido pedido = new Pedido(List.of(item), null, "NORMAL");

        double total = pedido.calcularTotal();

        assertEquals(210 - (210 * 0.01), total, 0.01); // aplica cashback
    }

    @Test
    public void deveCobrarFreteInteriorAbaixo200() {
        Produto p1 = new Produto("Camisa", "ROUPA", 100, true, 5);
        ItemPedido item = new ItemPedido(p1, 1);
        Pedido pedido = new Pedido(List.of(item), null, "INTERIOR");

        double total = pedido.calcularTotal();

        // subtotal = 100, frete = 30, cashback = 1
        assertEquals(129, total, 0.01);
    }

    @Test
    public void naoDevePermitirProdutoInativo() {
        Produto p1 = new Produto("Notebook", "ELETRONICO", 2000, false, 2);
        assertThrows(RuntimeException.class, () -> new ItemPedido(p1, 1));
    }

    @Test
    public void naoDevePermitirEstoqueInsuficiente() {
        Produto p1 = new Produto("Mouse", "ELETRONICO", 50, true, 1);
        assertThrows(RuntimeException.class, () -> new ItemPedido(p1, 2));
    }

    @Test
    public void deveAplicarImpostoSomenteEmEletronico() {
        Produto p1 = new Produto("Celular", "ELETRONICO", 1000, true, 2);
        Produto p2 = new Produto("Livro", "LIVRO", 100, true, 2);
        ItemPedido i1 = new ItemPedido(p1, 1);
        ItemPedido i2 = new ItemPedido(p2, 1);
        Pedido pedido = new Pedido(List.of(i1, i2), null, "NORMAL");

        double total = pedido.calcularTotal();
        // subtotal = 1100, imposto = 180, cashback = 11
        assertEquals(1269, total, 0.01);
    }
}
