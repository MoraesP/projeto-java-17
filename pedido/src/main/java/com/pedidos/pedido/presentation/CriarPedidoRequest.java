package com.pedidos.pedido.presentation;

import java.util.List;

public record CriarPedidoRequest(
        String clienteEmail,
        EnderecoRequest enderecoEntrega,
        List<ItemPedidoRequest> itens) {
}