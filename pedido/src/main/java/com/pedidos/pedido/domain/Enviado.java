package com.pedidos.pedido.domain;

public record Enviado() implements StatusPedido {

    @Override
    public StatusPedido pagar() {
        throw new IllegalStateException("pedido já enviado não pode ser pago novamente");
    }

    @Override
    public StatusPedido enviar() {
        throw new IllegalStateException("pedido já foi enviado");
    }

    @Override
    public StatusPedido cancelar() {
        throw new IllegalStateException("pedido já enviado não pode mais ser cancelado");
    }
}