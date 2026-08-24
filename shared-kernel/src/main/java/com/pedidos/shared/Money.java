package com.pedidos.shared;

import java.math.BigDecimal;

public record Money(BigDecimal valor, String moeda) {

    public Money {
        if (valor == null) {
            throw new IllegalArgumentException("valor não pode ser nulo");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("valor não pode ser negativo");
        }
        if (moeda == null || moeda.isBlank()) {
            throw new IllegalArgumentException("moeda é obrigatória");
        }
    }

    public Money somar(Money outro) {
        validarMesmaMoeda(outro);
        return new Money(this.valor.add(outro.valor), this.moeda);
    }

    public Money multiplicar(int quantidade) {
        return new Money(this.valor.multiply(BigDecimal.valueOf(quantidade)), this.moeda);
    }

    private void validarMesmaMoeda(Money outro) {
        if (!this.moeda.equals(outro.moeda)) {
            throw new IllegalArgumentException(
                    "não é possível operar valores de moedas diferentes: " + this.moeda + " e " + outro.moeda);
        }
    }
}