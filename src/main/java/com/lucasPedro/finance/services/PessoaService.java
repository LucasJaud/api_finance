package com.lucasPedro.finance.services;

import com.lucasPedro.finance.dtos.CreatePessoaRequest;
import com.lucasPedro.finance.dtos.PessoaDTO;
import com.lucasPedro.finance.exceptions.PessoaNotFound;
import com.lucasPedro.finance.models.Endereco;
import com.lucasPedro.finance.models.Pessoa;
import com.lucasPedro.finance.repositories.PessoaRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository){
        this.pessoaRepository = pessoaRepository;
    }

    @Transactional
    public Pessoa create(CreatePessoaRequest request){
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(request.nome());
        pessoa.setEndereco(new Endereco(
                request.logradouro(),
                request.numero(),
                request.complemento(),
                request.bairo(),
                request.cep(),
                request.cidade(),
                request.estado()));
        pessoa.setAtivo(true);
        return pessoaRepository.save(pessoa);
    }

    public PessoaDTO getPessoa(Long id) throws PessoaNotFound{
        Pessoa pessoa = pessoaRepository.findById(id).orElseThrow(() -> new PessoaNotFound("Pessoa com o id "+ id + "nao encontrada"));
        return new PessoaDTO(pessoa);
    }

    public Page<PessoaDTO> getAll(Pageable pageable){
        return pessoaRepository.findAll(pageable).map(PessoaDTO::new);
    }

    @Transactional
    public PessoaDTO atualizar(@Valid Pessoa request) {
        if(request.getId() == null){
            throw new RuntimeException("Id da pessoa nullo");
        }

        Pessoa pessoa = pessoaRepository.save(request);
        return new PessoaDTO(pessoa);
    }
}
