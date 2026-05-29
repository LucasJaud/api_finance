package com.lucasPedro.finance.dtos;

import jakarta.validation.constraints.NotEmpty;

public record CreatePessoaRequest(
        @NotEmpty String nome,
        @NotEmpty String bairo,
        @NotEmpty String cidade,
        @NotEmpty String cep,
        @NotEmpty String logradouro,
        @NotEmpty String estado,
        @NotEmpty  String numero,
        String complemento
) {
}
