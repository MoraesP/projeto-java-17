package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.Pedido;

import java.util.Optional;

public abstract class ValidadorPedido {

    private ValidadorPedido proximo;

    public ValidadorPedido encadear(ValidadorPedido proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public final Optional<String> validar(Pedido pedido) {
        Optional<String> erro = validarRegra(pedido);
        if (erro.isPresent()) {
            return erro;
        }
        return proximo == null ? Optional.empty() : proximo.validar(pedido);
    }

    protected abstract Optional<String> validarRegra(Pedido pedido);
}