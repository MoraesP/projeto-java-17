package com.pedidos.pedido.domain;

import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.PedidoId;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private final PedidoId id;
    private final Email clienteEmail;
    private final Endereco enderecoEntrega;
    private final List<ItemPedido> itens;
    private final List<Object> eventos = new ArrayList<>();
    private StatusPedido status;

    private Pedido(PedidoId id, Email clienteEmail, Endereco enderecoEntrega,
            List<ItemPedido> itens, StatusPedido status) {
        this.id = id;
        this.clienteEmail = clienteEmail;
        this.enderecoEntrega = enderecoEntrega;
        this.itens = itens;
        this.status = status;
    }

    public static Pedido criar(Email clienteEmail, Endereco enderecoEntrega, List<ItemPedido> itens) {
        if (clienteEmail == null) {
            throw new IllegalArgumentException("clienteEmail é obrigatório");
        }
        if (enderecoEntrega == null) {
            throw new IllegalArgumentException("enderecoEntrega é obrigatório");
        }
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("pedido precisa de pelo menos um item");
        }

        Pedido pedido = new Pedido(
                PedidoId.novo(), clienteEmail, enderecoEntrega, List.copyOf(itens), new Pendente());

        pedido.eventos.add(new PedidoCriado(pedido.id, pedido.total()));

        return pedido;
    }

    public static Pedido reconstituir(PedidoId id, Email clienteEmail, Endereco enderecoEntrega,
            List<ItemPedido> itens, StatusPedido status) {
        return new Pedido(id, clienteEmail, enderecoEntrega, List.copyOf(itens), status);
    }

    public void pagar() {
        this.status = this.status.pagar();
    }

    public void enviar() {
        this.status = this.status.enviar();
    }

    public void cancelar() {
        this.status = this.status.cancelar();
    }

    public Money total() {
        return itens.stream()
                .map(ItemPedido::subtotal)
                .reduce(Money::somar)
                .orElseThrow(() -> new IllegalStateException("pedido sem itens"));
    }

    public PedidoId id() {
        return id;
    }

    public Email clienteEmail() {
        return clienteEmail;
    }

    public Endereco enderecoEntrega() {
        return enderecoEntrega;
    }

    public List<ItemPedido> itens() {
        return List.copyOf(itens);
    }

    public StatusPedido status() {
        return status;
    }

    public List<Object> eventosPendentes() {
        return List.copyOf(eventos);
    }
}