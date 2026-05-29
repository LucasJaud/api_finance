package com.lucasPedro.finance.controllers;

import com.lucasPedro.finance.dtos.CreatePessoaRequest;
import com.lucasPedro.finance.dtos.PessoaDTO;
import com.lucasPedro.finance.dtos.PessoaUpdateDTO;
import com.lucasPedro.finance.models.Pessoa;
import com.lucasPedro.finance.services.PessoaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/pessoa")
public class PessoaController {

    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService){
        this.pessoaService = pessoaService;
    }

    @PostMapping
    public ResponseEntity<PessoaDTO> create(@RequestBody @Valid CreatePessoaRequest request,
                                            UriComponentsBuilder uriComponentsBuilder){
        Pessoa p = pessoaService.create(request);

        URI uri = uriComponentsBuilder.path("/pessoa/{id}").buildAndExpand(p.getId()).toUri();
        return ResponseEntity.created(uri).body(new PessoaDTO(p));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaDTO> getPessoa(@PathVariable Long id){
        return ResponseEntity.ok(pessoaService.getPessoa(id));
    }

    @GetMapping
    public ResponseEntity<Page<PessoaDTO>> getAll(Pageable pageable){
        return ResponseEntity.ok(pessoaService.getAll(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PessoaDTO> atualizar(@RequestBody @Valid PessoaUpdateDTO request,
                                               @PathVariable Long id){
            return ResponseEntity.ok(pessoaService.atualizar(request,id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        pessoaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
