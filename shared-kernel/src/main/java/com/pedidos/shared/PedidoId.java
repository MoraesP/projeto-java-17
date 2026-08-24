package com.pedidos.shared;

import java.util.UUID;

public record PedidoId(UUID valor) {

    public PedidoId {
        if (valor == null) {
            throw new IllegalArgumentException("id do pedido não pode ser nulo");
        }
    }

    public static PedidoId novo() {
        return new PedidoId(UUID.randomUUID());
    }
}