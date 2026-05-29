package com.lucasPedro.finance.controllers;

import com.lucasPedro.finance.dtos.CreateLancamentoRequest;
import com.lucasPedro.finance.dtos.LancamentoDTO;
import com.lucasPedro.finance.dtos.LancamentoUpdateDTO;
import com.lucasPedro.finance.models.Lancamento;
import com.lucasPedro.finance.models.Pessoa;
import com.lucasPedro.finance.services.LancamentoService;
import com.lucasPedro.finance.services.PessoaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/lancamento")
public class LancamentoController {

    private final LancamentoService lancamentoService;
    private final PessoaService pessoaService;

    public LancamentoController(LancamentoService lancamentoService, PessoaService pessoaService) {
        this.lancamentoService = lancamentoService;
        this.pessoaService = pessoaService;
    }

    @GetMapping()
    public ResponseEntity<Page<LancamentoDTO>> getAll(Pageable pageable){
        return ResponseEntity.ok(lancamentoService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LancamentoDTO> get(@PathVariable Long id){
        return ResponseEntity.ok(lancamentoService.get(id));
    }

    @GetMapping("/pessoa/{id}")
    public ResponseEntity<Page<LancamentoDTO>> getFromPessoa(@PathVariable Long id, Pageable pageable){
        Pessoa pessoa = pessoaService.getPessoa(id).pessoa();
        return ResponseEntity.ok(lancamentoService.getByPessoa(pessoa, pageable));
    }

    @PostMapping
    public ResponseEntity<LancamentoDTO> create(@RequestBody @Valid CreateLancamentoRequest request, UriComponentsBuilder uriBuilder){
        Lancamento lancamento = lancamentoService.create(request);
        URI uri = uriBuilder.path("/lancamento/{id}").buildAndExpand(lancamento.getId()).toUri();
        return ResponseEntity.created(uri).body(new LancamentoDTO(lancamento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LancamentoDTO> update(@RequestBody @Valid LancamentoUpdateDTO lancamentoDTO, @PathVariable Long id){
        return ResponseEntity.ok().body(lancamentoService.update(lancamentoDTO, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        lancamentoService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
