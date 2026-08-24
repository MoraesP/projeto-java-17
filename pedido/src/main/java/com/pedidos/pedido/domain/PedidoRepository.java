package com.pedidos.pedido.domain;

import com.pedidos.shared.PedidoId;

import java.util.Optional;

public interface PedidoRepository {

    void salvar(Pedido pedido);

    Optional<Pedido> buscarPorId(PedidoId id);
}