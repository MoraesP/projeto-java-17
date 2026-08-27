package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.Pedido;
import com.pedidos.pedido.domain.PedidoRepository;
import com.pedidos.shared.PedidoId;

import java.util.Optional;

public class BuscarPedido {

    private final PedidoRepository pedidoRepository;

    public BuscarPedido(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Optional<Pedido> executar(PedidoId id) {
        return pedidoRepository.buscarPorId(id);
    }
}