package com.lucasPedro.finance.repositories;

import com.lucasPedro.finance.models.Lancamento;
import com.lucasPedro.finance.models.Pessoa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

    Page<Lancamento> findByPessoa(Pessoa pessoa, Pageable pageable);
}
