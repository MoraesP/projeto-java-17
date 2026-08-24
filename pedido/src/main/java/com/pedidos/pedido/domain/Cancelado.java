package com.pedidos.pedido.domain;

public record Cancelado() implements StatusPedido {

    @Override
    public StatusPedido pagar() {
        throw new IllegalStateException("pedido cancelado não pode ser pago");
    }

    @Override
    public StatusPedido enviar() {
        throw new IllegalStateException("pedido cancelado não pode ser enviado");
    }

    @Override
    public StatusPedido cancelar() {
        throw new IllegalStateException("pedido já está cancelado");
    }
}