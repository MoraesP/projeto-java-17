package com.pedidos.pedido.domain;

public record Pendente() implements StatusPedido {

    @Override
    public StatusPedido pagar() {
        return new Pago();
    }

    @Override
    public StatusPedido enviar() {
        throw new IllegalStateException("pedido pendente não pode ser enviado antes de ser pago");
    }

    @Override
    public StatusPedido cancelar() {
        return new Cancelado();
    }
}