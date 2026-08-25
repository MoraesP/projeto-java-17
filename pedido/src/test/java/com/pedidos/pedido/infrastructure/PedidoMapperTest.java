package com.pedidos.pedido.infrastructure;

import com.pedidos.pedido.domain.Cancelado;
import com.pedidos.pedido.domain.Enviado;
import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pago;
import com.pedidos.pedido.domain.Pedido;
import com.pedidos.pedido.domain.Pendente;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.ProdutoId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PedidoMapperTest {

    private final PedidoMapper mapper = new PedidoMapper();

    private final Email clienteEmail = new Email("cliente@example.com");
    private final Endereco endereco = new Endereco(
            "Rua das Flores", "123", "Apto 45", "Centro", "São Paulo", "SP", "01310-100");

    private ItemPedido itemDe(String nome, int quantidade, String preco) {
        return new ItemPedido(ProdutoId.novo(), nome, quantidade, new Money(new BigDecimal(preco), "BRL"));
    }

    @Test
    void devePreservarDadosBasicosNoRoundTrip() {
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 2, "150.00")));

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertEquals(original.id(), reconstruido.id());
        assertEquals(original.clienteEmail(), reconstruido.clienteEmail());
        assertEquals(original.enderecoEntrega(), reconstruido.enderecoEntrega());
        assertEquals(original.total(), reconstruido.total());
    }

    @Test
    void devePreservarItensNoRoundTrip() {
        ItemPedido item = itemDe("Teclado", 3, "150.00");
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(item));

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertEquals(1, reconstruido.itens().size());
        ItemPedido itemReconstruido = reconstruido.itens().get(0);
        assertEquals(item.produtoId(), itemReconstruido.produtoId());
        assertEquals(item.nomeProduto(), itemReconstruido.nomeProduto());
        assertEquals(item.quantidade(), itemReconstruido.quantidade());
        assertEquals(item.precoUnitario(), itemReconstruido.precoUnitario());
    }

    @Test
    void devePreservarStatusPendenteNoRoundTrip() {
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertInstanceOf(Pendente.class, reconstruido.status());
    }

    @Test
    void devePreservarStatusPagoNoRoundTrip() {
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));
        original.pagar();

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertInstanceOf(Pago.class, reconstruido.status());
    }

    @Test
    void devePreservarStatusEnviadoNoRoundTrip() {
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));
        original.pagar();
        original.enviar();

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertInstanceOf(Enviado.class, reconstruido.status());
    }

    @Test
    void devePreservarStatusCanceladoNoRoundTrip() {
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));
        original.cancelar();

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertInstanceOf(Cancelado.class, reconstruido.status());
    }

    @Test
    void naoDeveDispararNovoEventoPedidoCriadoAoReconstituir() {
        Pedido original = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));

        Pedido reconstruido = mapper.paraDominio(mapper.paraEntity(original));

        assertTrue(reconstruido.eventosPendentes().isEmpty());
    }
}