package com.pedidos.pedido.presentation;

import com.pedidos.pedido.application.BuscarPedido;
import com.pedidos.pedido.application.CriarPedido;
import com.pedidos.pedido.application.CriarPedidoComando;
import com.pedidos.pedido.domain.ItemPedido;
import com.pedidos.pedido.domain.Pedido;
import com.pedidos.pedido.domain.PedidoResult;
import com.pedidos.shared.Email;
import com.pedidos.shared.Endereco;
import com.pedidos.shared.Money;
import com.pedidos.shared.PedidoId;
import com.pedidos.shared.ProdutoId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final CriarPedido criarPedido;
    private final BuscarPedido buscarPedido;

    public PedidoController(CriarPedido criarPedido, BuscarPedido buscarPedido) {
        this.criarPedido = criarPedido;
        this.buscarPedido = buscarPedido;
    }

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody CriarPedidoRequest request) {
        CriarPedidoComando comando;
        try {
            comando = paraComando(request);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

        PedidoResult resultado = criarPedido.executar(comando);

        if (resultado instanceof PedidoResult.Sucesso sucesso) {
            return ResponseEntity.status(201).body(paraResponse(sucesso.pedido()));
        }

        PedidoResult.Falha falha = (PedidoResult.Falha) resultado;
        return ResponseEntity.badRequest().body(falha.motivo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable UUID id) {
        return buscarPedido.executar(new PedidoId(id))
                .map(this::paraResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    private CriarPedidoComando paraComando(CriarPedidoRequest request) {
        Email email = new Email(request.clienteEmail());

        EnderecoRequest e = request.enderecoEntrega();
        Endereco endereco = new Endereco(
                e.logradouro(), e.numero(), e.complemento(), e.bairro(), e.cidade(), e.estado(), e.cep());

        List<ItemPedido> itens = request.itens().stream()
                .map(this::paraItemPedido)
                .collect(Collectors.toList());

        return new CriarPedidoComando(email, endereco, itens);
    }

    private ItemPedido paraItemPedido(ItemPedidoRequest item) {
        ProdutoId produtoId = (item.produtoId() == null || item.produtoId().isBlank())
                ? ProdutoId.novo()
                : new ProdutoId(UUID.fromString(item.produtoId()));

        Money preco = new Money(item.precoUnitario(), item.moeda());

        return new ItemPedido(produtoId, item.nomeProduto(), item.quantidade(), preco);
    }

    private PedidoResponse paraResponse(Pedido pedido) {
        List<ItemPedidoResponse> itens = pedido.itens().stream()
                .map(item -> new ItemPedidoResponse(
                        item.produtoId().valor(),
                        item.nomeProduto(),
                        item.quantidade(),
                        item.precoUnitario().valor(),
                        item.precoUnitario().moeda(),
                        item.subtotal().valor()))
                .collect(Collectors.toList());

        EnderecoResponse endereco = new EnderecoResponse(
                pedido.enderecoEntrega().logradouro(),
                pedido.enderecoEntrega().numero(),
                pedido.enderecoEntrega().complemento(),
                pedido.enderecoEntrega().bairro(),
                pedido.enderecoEntrega().cidade(),
                pedido.enderecoEntrega().estado(),
                pedido.enderecoEntrega().cep());

        return new PedidoResponse(
                pedido.id().valor(),
                pedido.clienteEmail().valor(),
                endereco,
                pedido.status().getClass().getSimpleName(),
                pedido.total().valor(),
                pedido.total().moeda(),
                itens);
    }
}