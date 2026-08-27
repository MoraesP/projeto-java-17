package com.pedidos.pedido.presentation;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record PedidoResponse(
        UUID id,
        String clienteEmail,
        EnderecoResponse enderecoEntrega,
        String status,
        BigDecimal total,
        String moeda,
        List<ItemPedidoResponse> itens) {
}