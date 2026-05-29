package com.lucasPedro.finance.dtos;

import jakarta.validation.constraints.NotEmpty;

public record CreateCategoriaRequest(@NotEmpty String nome) {
}
