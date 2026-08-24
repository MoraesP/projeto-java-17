package com.pedidos.pedido.domain;

public sealed interface StatusPedido permits Pendente, Pago, Enviado, Cancelado {

    StatusPedido pagar();

    StatusPedido enviar();

    StatusPedido cancelar();

}