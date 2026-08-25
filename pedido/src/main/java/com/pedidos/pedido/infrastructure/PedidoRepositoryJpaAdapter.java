package com.pedidos.pedido.infrastructure;

import com.pedidos.pedido.domain.Pedido;
import com.pedidos.pedido.domain.PedidoRepository;
import com.pedidos.shared.PedidoId;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PedidoRepositoryJpaAdapter implements PedidoRepository {

    private final PedidoJpaRepository jpaRepository;
    private final PedidoMapper mapper = new PedidoMapper();

    public PedidoRepositoryJpaAdapter(PedidoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void salvar(Pedido pedido) {
        jpaRepository.save(mapper.paraEntity(pedido));
    }

    @Override
    public Optional<Pedido> buscarPorId(PedidoId id) {
        return jpaRepository.findById(id.valor())
                .map(mapper::paraDominio);
    }
}