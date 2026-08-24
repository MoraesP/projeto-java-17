package com.pedidos.pedido.domain;

import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.ProdutoId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    private final Email clienteEmail = new Email("cliente@example.com");
    private final Endereco endereco = new Endereco(
            "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310-100");

    private ItemPedido itemDe(String nome, int quantidade, String preco) {
        return new ItemPedido(ProdutoId.novo(), nome, quantidade, new Money(new BigDecimal(preco), "BRL"));
    }

    @Test
    void deveCriarPedidoValidoComStatusPendente() {
        List<ItemPedido> itens = List.of(itemDe("Teclado", 1, "150.00"));

        Pedido pedido = Pedido.criar(clienteEmail, endereco, itens);

        assertNotNull(pedido.id());
        assertEquals(clienteEmail, pedido.clienteEmail());
        assertEquals(endereco, pedido.enderecoEntrega());
        assertInstanceOf(Pendente.class, pedido.status());
    }

    @Test
    void deveCalcularTotalSomandoSubtotalDosItens() {
        List<ItemPedido> itens = List.of(
                itemDe("Teclado", 2, "150.00"),
                itemDe("Mouse", 1, "80.00"));

        Pedido pedido = Pedido.criar(clienteEmail, endereco, itens);

        assertEquals(new BigDecimal("380.00"), pedido.total().valor());
    }

    @Test
    void deveDispararEventoPedidoCriado() {
        List<ItemPedido> itens = List.of(itemDe("Teclado", 1, "150.00"));

        Pedido pedido = Pedido.criar(clienteEmail, endereco, itens);

        assertEquals(1, pedido.eventosPendentes().size());
        assertInstanceOf(PedidoCriado.class, pedido.eventosPendentes().get(0));

        PedidoCriado evento = (PedidoCriado) pedido.eventosPendentes().get(0);
        assertEquals(pedido.id(), evento.pedidoId());
        assertEquals(pedido.total(), evento.total());
    }

    @Test
    void deveRejeitarCriacaoSemItens() {
        assertThrows(IllegalArgumentException.class,
                () -> Pedido.criar(clienteEmail, endereco, List.of()));
    }

    @Test
    void deveRejeitarCriacaoComEmailNulo() {
        List<ItemPedido> itens = List.of(itemDe("Teclado", 1, "150.00"));

        assertThrows(IllegalArgumentException.class,
                () -> Pedido.criar(null, endereco, itens));
    }

    @Test
    void naoDevePermitirMutarListaDeItensPorFora() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        assertThrows(UnsupportedOperationException.class,
                () -> pedido.itens().add(itemDe("Mouse", 1, "80.00")));
    }

    @Test
    void naoDeveSerAfetadoPorMutacaoNaListaOriginalPassada() {
        List<ItemPedido> itensOriginais = new ArrayList<>();
        itensOriginais.add(itemDe("Teclado", 1, "150.00"));

        Pedido pedido = Pedido.criar(clienteEmail, endereco, itensOriginais);
        itensOriginais.add(itemDe("Mouse", 1, "80.00"));

        assertEquals(1, pedido.itens().size());
    }

    @Test
    void devePermitirFluxoCompletoPendentePagoEnviado() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        pedido.pagar();
        assertInstanceOf(Pago.class, pedido.status());

        pedido.enviar();
        assertInstanceOf(Enviado.class, pedido.status());
    }

    @Test
    void naoDevePermitirEnviarSemPagar() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        assertThrows(IllegalStateException.class, pedido::enviar);
    }

    @Test
    void devePermitirCancelarPedidoPendente() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        pedido.cancelar();

        assertInstanceOf(Cancelado.class, pedido.status());
    }
}