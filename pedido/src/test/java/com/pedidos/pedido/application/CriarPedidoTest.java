package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.PedidoRepository;
import com.pedidos.pedido.domain.PedidoResult;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.ProdutoId;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CriarPedidoTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private ValidadorPedido pipelineValidacao;

    private final Email clienteEmail = new Email("cliente@example.com");
    private final Endereco endereco = new Endereco(
            "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310-100");

    private ItemPedido itemDe(String nome, int quantidade, String preco) {
        return new ItemPedido(ProdutoId.novo(), nome, quantidade, new Money(new BigDecimal(preco), "BRL"));
    }

    @Test
    void deveRetornarSucessoESalvarQuandoTudoValido() {
        when(pipelineValidacao.validar(any())).thenReturn(Optional.empty());

        CriarPedido useCase = new CriarPedido(pedidoRepository, pipelineValidacao);
        CriarPedidoComando comando = new CriarPedidoComando(
                clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        PedidoResult resultado = useCase.executar(comando);

        assertInstanceOf(PedidoResult.Sucesso.class, resultado);
        verify(pedidoRepository, times(1)).salvar(any());
    }

    @Test
    void deveRetornarFalhaSemSalvarQuandoFactoryRejeitaPedido() {
        CriarPedido useCase = new CriarPedido(pedidoRepository, pipelineValidacao);
        CriarPedidoComando comando = new CriarPedidoComando(clienteEmail, endereco, List.of());

        PedidoResult resultado = useCase.executar(comando);

        assertInstanceOf(PedidoResult.Falha.class, resultado);
        verify(pedidoRepository, never()).salvar(any());
    }

    @Test
    void deveRetornarFalhaSemSalvarQuandoPipelineReprova() {
        when(pipelineValidacao.validar(any()))
                .thenReturn(Optional.of("valor total do pedido deve ser de pelo menos R$ 10.00"));

        CriarPedido useCase = new CriarPedido(pedidoRepository, pipelineValidacao);
        CriarPedidoComando comando = new CriarPedidoComando(
                clienteEmail, endereco, List.of(itemDe("Borracha", 1, "5.00")));

        PedidoResult resultado = useCase.executar(comando);

        assertInstanceOf(PedidoResult.Falha.class, resultado);
        PedidoResult.Falha falha = (PedidoResult.Falha) resultado;
        assertEquals("valor total do pedido deve ser de pelo menos R$ 10.00", falha.motivo());
        verify(pedidoRepository, never()).salvar(any());
    }
}