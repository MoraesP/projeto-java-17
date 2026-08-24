package com.pedidos.pedido.domain;

public sealed interface PedidoResult permits PedidoResult.Sucesso, PedidoResult.Falha {

    record Sucesso(Pedido pedido) implements PedidoResult {
    }

    record Falha(String motivo) implements PedidoResult {
    }
}