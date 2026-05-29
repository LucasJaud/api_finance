package com.lucasPedro.finance.dtos;

import com.lucasPedro.finance.models.TipoLancamento;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoUpdateDTO(
        @NotNull String descricao,
        @NotNull LocalDate dataVencimento,
        LocalDate dataPagamento,
        @NotNull BigDecimal valor,
        String observacao,
        Long pessoa,
        Long categoria,
        TipoLancamento tipo
        ) {
}
