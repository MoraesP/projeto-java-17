package com.pedidos.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EnderecoTest {

    @Test
    void deveCriarEnderecoValido() {
        Endereco endereco = new Endereco(
                "Rua das Flores", "123", "Apto 45", "Centro", "São Paulo", "sp", "01310-100");

        assertEquals("Rua das Flores", endereco.logradouro());
        assertEquals("123", endereco.numero());
        assertEquals("Apto 45", endereco.complemento());
        assertEquals("Centro", endereco.bairro());
        assertEquals("São Paulo", endereco.cidade());
        assertEquals("SP", endereco.estado());
        assertEquals("01310100", endereco.cep());
    }

    @Test
    void deveNormalizarComplementoEmBrancoParaNull() {
        Endereco endereco = new Endereco(
                "Rua das Flores", "123", "   ", "Centro", "São Paulo", "SP", "01310-100");

        assertNull(endereco.complemento());
    }

    @Test
    void devePermitirComplementoNulo() {
        Endereco endereco = new Endereco(
                "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310-100");

        assertNull(endereco.complemento());
    }

    @Test
    void deveRejeitarLogradouroEmBranco() {
        assertThrows(IllegalArgumentException.class,
                () -> new Endereco("  ", "123", null, "Centro", "São Paulo", "SP", "01310-100"));
    }

    @Test
    void deveRejeitarEstadoComTresLetras() {
        assertThrows(IllegalArgumentException.class,
                () -> new Endereco("Rua das Flores", "123", null, "Centro", "São Paulo", "SPX", "01310-100"));
    }

    @Test
    void deveNormalizarEstadoParaMaiusculo() {
        Endereco endereco = new Endereco(
                "Rua das Flores", "123", null, "Centro", "São Paulo", "sp", "01310-100");

        assertEquals("SP", endereco.estado());
    }

    @Test
    void deveAceitarCepComOuSemHifen() {
        Endereco comHifen = new Endereco(
                "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310-100");
        Endereco semHifen = new Endereco(
                "Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "01310100");

        assertEquals(comHifen, semHifen);
    }

    @Test
    void deveRejeitarCepComQuantidadeErradaDeDigitos() {
        assertThrows(IllegalArgumentException.class,
                () -> new Endereco("Rua das Flores", "123", null, "Centro", "São Paulo", "SP", "123"));
    }
}