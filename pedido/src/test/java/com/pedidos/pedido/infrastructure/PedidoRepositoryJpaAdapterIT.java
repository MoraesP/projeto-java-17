package com.pedidos.pedido.infrastructure;

import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pago;
import com.pedidos.pedido.domain.Pedido;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.PedidoId;
import com.pedidos.shared.ProdutoId;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(PedidoRepositoryJpaAdapter.class)
@Testcontainers
class PedidoRepositoryJpaAdapterIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16-alpine");

    @Autowired
    private PedidoRepositoryJpaAdapter repository;

    private final Email clienteEmail = new Email("cliente@example.com");
    private final Endereco endereco = new Endereco(
            "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310-100");

    private ItemPedido itemDe(String nome, int quantidade, String preco) {
        return new ItemPedido(ProdutoId.novo(), nome, quantidade, new Money(new BigDecimal(preco), "BRL"));
    }

    @Test
    void deveSalvarEBuscarPedidoPorId() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 2, "150.00")));

        repository.salvar(pedido);

        Optional<Pedido> encontrado = repository.buscarPorId(pedido.id());

        assertTrue(encontrado.isPresent());
        assertEquals(pedido.id(), encontrado.get().id());
        assertEquals(pedido.total(), encontrado.get().total());
        assertEquals(1, encontrado.get().itens().size());
    }

    @Test
    void devePreservarStatusPagoAposSalvarEBuscar() {
        Pedido pedido = Pedido.criar(clienteEmail, endereco, List.of(itemDe("Teclado", 1, "150.00")));
        pedido.pagar();

        repository.salvar(pedido);

        Optional<Pedido> encontrado = repository.buscarPorId(pedido.id());

        assertTrue(encontrado.isPresent());
        assertInstanceOf(Pago.class, encontrado.get().status());
    }

    @Test
    void deveRetornarVazioQuandoPedidoNaoExiste() {
        Optional<Pedido> encontrado = repository.buscarPorId(PedidoId.novo());

        assertTrue(encontrado.isEmpty());
    }
}