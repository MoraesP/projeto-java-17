package com.pedidos.pedido.domain;

import com.pedidos.shared.Money;
import com.pedidos.shared.PedidoId;

import java.time.Instant;

public record PedidoCriado(PedidoId pedidoId, Money total, Instant ocorridoEm) {

    public PedidoCriado(PedidoId pedidoId, Money total) {
        this(pedidoId, total, Instant.now());
    }
}