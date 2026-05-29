package com.lucasPedro.finance.controllers;

import com.lucasPedro.finance.dtos.CategoriaDTO;
import com.lucasPedro.finance.dtos.CreateCategoriaRequest;
import com.lucasPedro.finance.exceptions.CategoriaNotFound;
import com.lucasPedro.finance.models.Categoria;
import com.lucasPedro.finance.repositories.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("categoria")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }


    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> get(@PathVariable Long id){
        CategoriaDTO categoriaDTO = categoriaRepository.findById(id).map(CategoriaDTO::new)
                .orElseThrow(() -> new CategoriaNotFound("categoria nao encontrada"));
        return ResponseEntity.ok(categoriaDTO);
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> getAll(){
        return ResponseEntity.ok(categoriaRepository.findAll().stream().map(CategoriaDTO::new).toList());
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> create(@RequestBody @Valid CreateCategoriaRequest request, UriComponentsBuilder uriBuilder){
        Categoria categoria = new Categoria();
        categoria.setNome(request.nome());
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        URI uri = uriBuilder.path("categoria/{id}").buildAndExpand(categoriaSalva.getId()).toUri();
        return ResponseEntity.created(uri).body(new CategoriaDTO(categoriaSalva));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> update(@RequestBody @Valid CreateCategoriaRequest request,
                                               @PathVariable Long id){
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNotFound("categoria nao encontrada"));
        categoria.setNome(request.nome());
        Categoria categoriaSalva = categoriaRepository.save(categoria);
        return ResponseEntity.ok().body(new CategoriaDTO(categoriaSalva));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        categoriaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
