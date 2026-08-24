package com.pedidos.pedido.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StatusPedidoTest {

    @Test
    void pendentePagarViraPago() {
        StatusPedido status = new Pendente().pagar();

        assertInstanceOf(Pago.class, status);
    }

    @Test
    void pendenteCancelarViraCancelado() {
        StatusPedido status = new Pendente().cancelar();

        assertInstanceOf(Cancelado.class, status);
    }

    @Test
    void pendenteNaoPodeEnviar() {
        assertThrows(IllegalStateException.class, () -> new Pendente().enviar());
    }

    @Test
    void pagoEnviarViraEnviado() {
        StatusPedido status = new Pago().enviar();

        assertInstanceOf(Enviado.class, status);
    }

    @Test
    void pagoCancelarViraCancelado() {
        StatusPedido status = new Pago().cancelar();

        assertInstanceOf(Cancelado.class, status);
    }

    @Test
    void pagoNaoPodePagarDeNovo() {
        assertThrows(IllegalStateException.class, () -> new Pago().pagar());
    }

    @Test
    void enviadoENaoPodeNadaMaisEEstadoTerminal() {
        Enviado enviado = new Enviado();

        assertThrows(IllegalStateException.class, enviado::pagar);
        assertThrows(IllegalStateException.class, enviado::enviar);
        assertThrows(IllegalStateException.class, enviado::cancelar);
    }

    @Test
    void canceladoNaoPodeNadaMaisEEstadoTerminal() {
        Cancelado cancelado = new Cancelado();

        assertThrows(IllegalStateException.class, cancelado::pagar);
        assertThrows(IllegalStateException.class, cancelado::enviar);
        assertThrows(IllegalStateException.class, cancelado::cancelar);
    }

    @Test
    void fluxoCompletoFelizPendenteAtePago() {
        StatusPedido status = new Pendente();
        status = status.pagar();
        status = status.enviar();

        assertEquals(new Enviado(), status);
    }
}