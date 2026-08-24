package com.pedidos.shared;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoneyTest {

    @Test
    void deveCriarMoneyValido() {
        Money dinheiro = new Money(new BigDecimal("10.50"), "BRL");

        assertEquals(new BigDecimal("10.50"), dinheiro.valor());
        assertEquals("BRL", dinheiro.moeda());
    }

    @Test
    void deveRejeitarValorNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Money(null, "BRL"));
    }

    @Test
    void deveRejeitarValorNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Money(new BigDecimal("-1"), "BRL"));
    }

    @Test
    void deveRejeitarMoedaEmBranco() {
        assertThrows(IllegalArgumentException.class,
                () -> new Money(BigDecimal.TEN, " "));
    }

    @Test
    void deveSomarValoresDaMesmaMoeda() {
        Money a = new Money(new BigDecimal("10"), "BRL");
        Money b = new Money(new BigDecimal("5"), "BRL");

        Money resultado = a.somar(b);

        assertEquals(new BigDecimal("15"), resultado.valor());
    }

    @Test
    void naoDeveSomarMoedasDiferentes() {
        Money reais = new Money(new BigDecimal("10"), "BRL");
        Money dolares = new Money(new BigDecimal("5"), "USD");

        assertThrows(IllegalArgumentException.class,
                () -> reais.somar(dolares));
    }

    @Test
    void deveMultiplicarPelaQuantidade() {
        Money unitario = new Money(new BigDecimal("10"), "BRL");

        Money total = unitario.multiplicar(3);

        assertEquals(new BigDecimal("30"), total.valor());
    }

    @Test
    void doisMoneyComMesmoValorEMoedaDevemSerIguais() {
        Money a = new Money(new BigDecimal("10"), "BRL");
        Money b = new Money(new BigDecimal("10"), "BRL");

        assertEquals(a, b);
    }
}