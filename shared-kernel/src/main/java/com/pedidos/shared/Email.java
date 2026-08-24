package com.pedidos.shared;

import java.util.regex.Pattern;

public record Email(String valor) {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    public Email {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("email é obrigatório");
        }

        valor = valor.trim().toLowerCase();

        if (!EMAIL_PATTERN.matcher(valor).matches()) {
            throw new IllegalArgumentException("email inválido: " + valor);
        }
    }
}