package com.pedidos.pedido.presentation;

import java.math.BigDecimal;

public record ItemPedidoRequest(
        String produtoId,
        String nomeProduto,
        int quantidade,
        BigDecimal precoUnitario,
        String moeda) {
}