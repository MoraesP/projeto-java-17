package com.pedidos.pedido.domain;

import com.pedidos.shared.Money;
import com.pedidos.shared.ProdutoId;

public record ItemPedido(ProdutoId produtoId, String nomeProduto, int quantidade, Money precoUnitario) {

    public ItemPedido {
        if (produtoId == null) {
            throw new IllegalArgumentException("produtoId é obrigatório");
        }
        if (nomeProduto == null || nomeProduto.isBlank()) {
            throw new IllegalArgumentException("nomeProduto é obrigatório");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("quantidade deve ser maior que zero");
        }
        if (precoUnitario == null) {
            throw new IllegalArgumentException("precoUnitario é obrigatório");
        }
    }

    public Money subtotal() {
        return precoUnitario.multiplicar(quantidade);
    }
}