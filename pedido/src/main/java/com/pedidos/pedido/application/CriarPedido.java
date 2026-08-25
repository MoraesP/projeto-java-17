package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.Pedido;
import com.pedidos.pedido.domain.PedidoRepository;
import com.pedidos.pedido.domain.PedidoResult;

import java.util.Optional;

public class CriarPedido {

    private final PedidoRepository pedidoRepository;
    private final ValidadorPedido pipelineValidacao;

    public CriarPedido(PedidoRepository pedidoRepository, ValidadorPedido pipelineValidacao) {
        this.pedidoRepository = pedidoRepository;
        this.pipelineValidacao = pipelineValidacao;
    }

    public PedidoResult executar(CriarPedidoComando comando) {
        Pedido pedido;
        try {
            pedido = Pedido.criar(comando.clienteEmail(), comando.enderecoEntrega(), comando.itens());
        } catch (IllegalArgumentException e) {
            return new PedidoResult.Falha(e.getMessage());
        }

        Optional<String> erro = pipelineValidacao.validar(pedido);
        if (erro.isPresent()) {
            return new PedidoResult.Falha(erro.get());
        }

        pedidoRepository.salvar(pedido);
        return new PedidoResult.Sucesso(pedido);
    }
}