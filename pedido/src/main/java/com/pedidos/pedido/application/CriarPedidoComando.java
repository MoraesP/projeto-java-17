package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;

import java.util.List;

public record CriarPedidoComando(Email clienteEmail, Endereco enderecoEntrega, List<ItemPedido> itens) {
}