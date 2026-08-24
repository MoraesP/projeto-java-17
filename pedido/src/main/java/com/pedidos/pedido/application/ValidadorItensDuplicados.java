package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pedido;
import com.pedidos.shared.ProdutoId;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class ValidadorItensDuplicados extends ValidadorPedido {

    @Override
    protected Optional<String> validarRegra(Pedido pedido) {
        Set<ProdutoId> vistos = new HashSet<>();

        for (ItemPedido item : pedido.itens()) {
            if (!vistos.add(item.produtoId())) {
                return Optional.of("produto duplicado no pedido: " + item.nomeProduto());
            }
        }

        return Optional.empty();
    }
}