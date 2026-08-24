package com.pedidos.pedido.application;

import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pedido;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.ProdutoId;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidadorPedidoTest {

    private final Email clienteEmail = new Email("cliente@example.com");
    private final Endereco endereco = new Endereco(
            "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310-100");

    private ItemPedido itemDe(ProdutoId produtoId, String nome, int quantidade, String preco) {
        return new ItemPedido(produtoId, nome, quantidade, new Money(new BigDecimal(preco), "BRL"));
    }

    private ValidadorPedido cadeiaCompleta() {
        ValidadorPedido primeiro = new ValidadorValorMinimo();
        primeiro.encadear(new ValidadorQuantidadeMaximaPorItem())
                .encadear(new ValidadorItensDuplicados());
        return primeiro;
    }

    @Test
    void devePassarQuandoPedidoRespeitaTodasAsRegras() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco,
                List.of(itemDe(ProdutoId.novo(), "Teclado", 1, "150.00")));

        Optional<String> resultado = cadeiaCompleta().validar(pedido);

        assertTrue(resultado.isEmpty());
    }

    @Test
    void deveRejeitarQuandoValorTotalAbaixoDoMinimo() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco,
                List.of(itemDe(ProdutoId.novo(), "Borracha", 1, "5.00")));

        Optional<String> resultado = cadeiaCompleta().validar(pedido);

        assertTrue(resultado.isPresent());
        assertTrue(resultado.get().contains("valor total"));
    }

    @Test
    void deveRejeitarQuandoQuantidadeAcimaDoMaximo() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco,
                List.of(itemDe(ProdutoId.novo(), "Teclado", 101, "150.00")));

        Optional<String> resultado = cadeiaCompleta().validar(pedido);

        assertTrue(resultado.isPresent());
        assertTrue(resultado.get().contains("quantidade máxima"));
    }

    @Test
    void deveRejeitarQuandoHaProdutoDuplicado() {
        ProdutoId teclado = ProdutoId.novo();
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(
                itemDe(teclado, "Teclado", 1, "150.00"),
                itemDe(teclado, "Teclado", 2, "150.00")));

        Optional<String> resultado = cadeiaCompleta().validar(pedido);

        assertTrue(resultado.isPresent());
        assertTrue(resultado.get().contains("duplicado"));
    }

    @Test
    void devePararNaPrimeiraFalhaSemChecarOsProximosValidadores() {
        // viola valor mínimo E quantidade máxima ao mesmo tempo — só o primeiro da
        // corrente deve disparar
        Pedido pedido = Pedido.criar(clienteEmail, endereco,
                List.of(itemDe(ProdutoId.novo(), "Borracha", 200, "0.04")));

        Optional<String> resultado = cadeiaCompleta().validar(pedido);

        assertTrue(resultado.isPresent());
        assertTrue(resultado.get().contains("valor total"),
                "deveria ter parado no 1º validador (valor mínimo) e nem chegado no 2º");
    }
}