package com.pedidos.shared;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailTest {

    @Test
    void deveCriarEmailValido() {
        Email email = new Email("joao@example.com");

        assertEquals("joao@example.com", email.valor());
    }

    @Test
    void deveNormalizarParaMinusculoERemoverEspacos() {
        Email email = new Email("  JOAO@Example.COM  ");

        assertEquals("joao@example.com", email.valor());
    }

    @Test
    void deveRejeitarEmailNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Email(null));
    }

    @Test
    void deveRejeitarEmailEmBranco() {
        assertThrows(IllegalArgumentException.class,
                () -> new Email("   "));
    }

    @Test
    void deveRejeitarEmailSemArroba() {
        assertThrows(IllegalArgumentException.class,
                () -> new Email("joaoexample.com"));
    }

    @Test
    void deveRejeitarEmailSemDominio() {
        assertThrows(IllegalArgumentException.class,
                () -> new Email("joao@"));
    }

    @Test
    void doisEmailsNormalizadosParaOMesmoValorDevemSerIguais() {
        Email a = new Email("Joao@Example.com");
        Email b = new Email("joao@example.com");

        assertEquals(a, b);
    }
}