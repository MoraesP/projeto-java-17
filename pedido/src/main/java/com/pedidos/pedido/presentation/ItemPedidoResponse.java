package com.pedidos.pedido.presentation;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemPedidoResponse(
        UUID produtoId,
        String nomeProduto,
        int quantidade,
        BigDecimal precoUnitario,
        String moeda,
        BigDecimal subtotal) {
}