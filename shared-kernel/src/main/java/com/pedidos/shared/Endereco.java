package com.pedidos.shared;

import java.util.regex.Pattern;

public record Endereco(
        String logradouro,
        String numero,
        String complemento,
        String bairro,
        String cidade,
        String estado,
        String cep) {

    private static final Pattern CEP_PATTERN = Pattern.compile("^\\d{5}-?\\d{3}$");
    private static final Pattern ESTADO_PATTERN = Pattern.compile("^[A-Z]{2}$");

    public Endereco {
        exigirNaoEmBranco(logradouro, "logradouro");
        exigirNaoEmBranco(numero, "número");
        exigirNaoEmBranco(bairro, "bairro");
        exigirNaoEmBranco(cidade, "cidade");

        complemento = (complemento == null || complemento.isBlank())
                ? null
                : complemento.trim();

        if (estado == null || !ESTADO_PATTERN.matcher(estado.trim().toUpperCase()).matches()) {
            throw new IllegalArgumentException("estado deve ser a sigla de 2 letras, ex.: SP");
        }
        estado = estado.trim().toUpperCase();

        if (cep == null || !CEP_PATTERN.matcher(cep.trim()).matches()) {
            throw new IllegalArgumentException("CEP inválido: " + cep);
        }
        cep = cep.trim().replace("-", "");
    }

    private static void exigirNaoEmBranco(String valor, String nomeCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nomeCampo + " é obrigatório");
        }
    }
}