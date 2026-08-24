package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.Pedido;

import java.math.BigDecimal;
import java.util.Optional;

public class ValidadorValorMinimo extends ValidadorPedido {

    private static final BigDecimal VALOR_MINIMO = new BigDecimal("10.00");

    @Override
    protected Optional<String> validarRegra(Pedido pedido) {
        if (pedido.total().valor().compareTo(VALOR_MINIMO) < 0) {
            return Optional.of("valor total do pedido deve ser de pelo menos R$ " + VALOR_MINIMO);
        }
        return Optional.empty();
    }
}