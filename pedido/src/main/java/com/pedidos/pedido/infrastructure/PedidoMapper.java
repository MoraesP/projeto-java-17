package com.pedidos.pedido.infrastructure;

import com.pedidos.pedido.domain.Cancelado;
import com.pedidos.pedido.domain.Enviado;
import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pago;
import com.pedidos.pedido.domain.Pedido;
import com.pedidos.pedido.domain.Pendente;
import com.pedidos.pedido.domain.StatusPedido;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.PedidoId;
import com.pedidos.shared.ProdutoId;

import java.util.List;
import java.util.stream.Collectors;

public class PedidoMapper {

    public PedidoJpaEntity paraEntity(Pedido pedido) {
        List<ItemPedidoJpaEntity> itensEntity = pedido.itens().stream()
                .map(this::paraItemEntity)
                .collect(Collectors.toList());

        return new PedidoJpaEntity(
                pedido.id().valor(),
                pedido.clienteEmail().valor(),
                pedido.enderecoEntrega().logradouro(),
                pedido.enderecoEntrega().numero(),
                pedido.enderecoEntrega().complemento(),
                pedido.enderecoEntrega().bairro(),
                pedido.enderecoEntrega().cidade(),
                pedido.enderecoEntrega().estado(),
                pedido.enderecoEntrega().cep(),
                paraStatusJpa(pedido.status()),
                itensEntity);
    }

    public Pedido paraDominio(PedidoJpaEntity entity) {
        List<ItemPedido> itens = entity.getItens().stream()
                .map(this::paraItemDominio)
                .collect(Collectors.toList());

        Endereco endereco = new Endereco(
                entity.getLogradouro(), entity.getNumero(), entity.getComplemento(),
                entity.getBairro(), entity.getCidade(), entity.getEstado(), entity.getCep());

        return Pedido.reconstituir(
                new PedidoId(entity.getId()),
                new Email(entity.getClienteEmail()),
                endereco,
                itens,
                paraStatusDominio(entity.getStatus()));
    }

    private ItemPedidoJpaEntity paraItemEntity(ItemPedido item) {
        return new ItemPedidoJpaEntity(
                item.produtoId().valor(),
                item.nomeProduto(),
                item.quantidade(),
                item.precoUnitario().valor(),
                item.precoUnitario().moeda());
    }

    private ItemPedido paraItemDominio(ItemPedidoJpaEntity entity) {
        return new ItemPedido(
                new ProdutoId(entity.getProdutoId()),
                entity.getNomeProduto(),
                entity.getQuantidade(),
                new Money(entity.getPrecoValor(), entity.getPrecoMoeda()));
    }

    private PedidoJpaEntity.Status paraStatusJpa(StatusPedido status) {
        if (status instanceof Pendente) {
            return PedidoJpaEntity.Status.PENDENTE;
        }
        if (status instanceof Pago) {
            return PedidoJpaEntity.Status.PAGO;
        }
        if (status instanceof Enviado) {
            return PedidoJpaEntity.Status.ENVIADO;
        }
        if (status instanceof Cancelado) {
            return PedidoJpaEntity.Status.CANCELADO;
        }
        throw new IllegalStateException("status desconhecido: " + status);
    }

    private StatusPedido paraStatusDominio(PedidoJpaEntity.Status status) {
        return switch (status) {
            case PENDENTE -> new Pendente();
            case PAGO -> new Pago();
            case ENVIADO -> new Enviado();
            case CANCELADO -> new Cancelado();
        };
    }
}