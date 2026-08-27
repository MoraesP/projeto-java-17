package com.pedidos.pedido.infrastructure;

import com.pedidos.pedido.application.BuscarPedido;
import com.pedidos.pedido.application.CriarPedido;
import com.pedidos.pedido.application.ValidadorItensDuplicados;
import com.pedidos.pedido.application.ValidadorPedido;
import com.pedidos.pedido.application.ValidadorQuantidadeMaximaPorItem;
import com.pedidos.pedido.application.ValidadorValorMinimo;
import com.pedidos.pedido.domain.PedidoRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PedidoConfig {

    @Bean
    ValidadorPedido pipelineValidacaoPedido() {
        ValidadorPedido primeiro = new ValidadorValorMinimo();
        primeiro.encadear(new ValidadorQuantidadeMaximaPorItem())
                .encadear(new ValidadorItensDuplicados());
        return primeiro;
    }

    @Bean
    CriarPedido criarPedido(PedidoRepository pedidoRepository, ValidadorPedido pipelineValidacaoPedido) {
        return new CriarPedido(pedidoRepository, pipelineValidacaoPedido);
    }

    @Bean
    BuscarPedido buscarPedido(PedidoRepository pedidoRepository) {
        return new BuscarPedido(pedidoRepository);
    }
}