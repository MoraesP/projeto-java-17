package com.pedidos.pedido.domain;

public record Pago() implements StatusPedido {

    @Override
    public StatusPedido pagar() {
        throw new IllegalStateException("pedido já está pago");
    }

    @Override
    public StatusPedido enviar() {
        return new Enviado();
    }

    @Override
    public StatusPedido cancelar() {
        return new Cancelado();
    }
}