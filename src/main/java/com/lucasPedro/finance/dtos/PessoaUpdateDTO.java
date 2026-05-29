package com.lucasPedro.finance.dtos;

import com.lucasPedro.finance.models.Endereco;

public record PessoaUpdateDTO(String nome, Boolean ativo, Endereco endereco) {
}
