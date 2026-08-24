package com.pedidos.shared;

import java.util.UUID;

public record ProdutoId(UUID valor) {

    public ProdutoId {
        if (valor == null) {
            throw new IllegalArgumentException("id do produto não pode ser nulo");
        }
    }

    public static ProdutoId novo() {
        return new ProdutoId(UUID.randomUUID());
    }
}