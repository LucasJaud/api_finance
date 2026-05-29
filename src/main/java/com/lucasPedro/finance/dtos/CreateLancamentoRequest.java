package com.lucasPedro.finance.dtos;

import com.lucasPedro.finance.models.TipoLancamento;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public record CreateLancamentoRequest(@NotEmpty String descricao,
                                      @NotNull LocalDate dataVencimento,
                                      @NotNull BigDecimal valor,
                                      @NotEmpty String tipo,
                                      @NotNull Long categoria,
                                      @NotNull Long pessoa
                                      ) {

}
