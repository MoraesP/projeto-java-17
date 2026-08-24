package com.pedidos.pedido.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.pedidos.shared.Money;
import com.pedidos.shared.ProdutoId;

class ItemPedidoTest {

    private final ProdutoId produtoId = ProdutoId.novo();
    private final Money precoUnitario = new Money(new BigDecimal("25.00"), "BRL");

    @Test
    void deveCriarItemValido() {
        ItemPedido item = new ItemPedido(produtoId, "Teclado Mecânico", 2, precoUnitario);

        assertEquals(produtoId, item.produtoId());
        assertEquals("Teclado Mecânico", item.nomeProduto());
        assertEquals(2, item.quantidade());
        assertEquals(precoUnitario, item.precoUnitario());
    }

    @Test
    void deveRejeitarProdutoIdNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new ItemPedido(null, "Teclado Mecânico", 2, precoUnitario));
    }

    @Test
    void deveRejeitarNomeProdutoEmBranco() {
        assertThrows(IllegalArgumentException.class,
                () -> new ItemPedido(produtoId, "  ", 2, precoUnitario));
    }

    @Test
    void deveRejeitarQuantidadeZero() {
        assertThrows(IllegalArgumentException.class,
                () -> new ItemPedido(produtoId, "Teclado Mecânico", 0, precoUnitario));
    }

    @Test
    void deveRejeitarQuantidadeNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> new ItemPedido(produtoId, "Teclado Mecânico", -1, precoUnitario));
    }

    @Test
    void deveRejeitarPrecoUnitarioNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new ItemPedido(produtoId, "Teclado Mecânico", 2, null));
    }

    @Test
    void deveCalcularSubtotalMultiplicandoPrecoPelaQuantidade() {
        ItemPedido item = new ItemPedido(produtoId, "Teclado Mecânico", 3, precoUnitario);

        Money subtotal = item.subtotal();

        assertEquals(new BigDecimal("75.00"), subtotal.valor());
        assertEquals("BRL", subtotal.moeda());
    }
}