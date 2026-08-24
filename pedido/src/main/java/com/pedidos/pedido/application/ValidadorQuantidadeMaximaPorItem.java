package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pedido;

import java.util.Optional;

public class ValidadorQuantidadeMaximaPorItem extends ValidadorPedido {

    private static final int QUANTIDADE_MAXIMA = 100;

    @Override
    protected Optional<String> validarRegra(Pedido pedido) {
        for (ItemPedido item : pedido.itens()) {
            if (item.quantidade() > QUANTIDADE_MAXIMA) {
                return Optional.of(
                        "quantidade máxima por item é " + QUANTIDADE_MAXIMA + " (produto: " + item.nomeProduto() + ")");
            }
        }
        return Optional.empty();
    }
}