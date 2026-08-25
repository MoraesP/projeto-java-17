package com.pedidos.pedido.infrastructure;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.util.UUID;

@Embeddable
public class ItemPedidoJpaEntity {

    @Column(name = "produto_id", nullable = false)
    private UUID produtoId;

    @Column(name = "nome_produto", nullable = false)
    private String nomeProduto;

    @Column(nullable = false)
    private int quantidade;

    @Column(name = "preco_valor", nullable = false)
    private BigDecimal precoValor;

    @Column(name = "preco_moeda", nullable = false)
    private String precoMoeda;

    protected ItemPedidoJpaEntity() {
    }

    public ItemPedidoJpaEntity(UUID produtoId, String nomeProduto, int quantidade,
            BigDecimal precoValor, String precoMoeda) {
        this.produtoId = produtoId;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoValor = precoValor;
        this.precoMoeda = precoMoeda;
    }

    public UUID getProdutoId() {
        return produtoId;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoValor() {
        return precoValor;
    }

    public String getPrecoMoeda() {
        return precoMoeda;
    }
}