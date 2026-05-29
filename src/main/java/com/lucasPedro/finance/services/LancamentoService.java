package com.lucasPedro.finance.services;

import com.lucasPedro.finance.dtos.CategoriaDTO;
import com.lucasPedro.finance.dtos.CreateLancamentoRequest;
import com.lucasPedro.finance.dtos.LancamentoDTO;
import com.lucasPedro.finance.exceptions.CategoriaNotFound;
import com.lucasPedro.finance.exceptions.LancamentoNotFound;
import com.lucasPedro.finance.exceptions.PessoaNotFound;
import com.lucasPedro.finance.exceptions.TipoInvalido;
import com.lucasPedro.finance.models.Categoria;
import com.lucasPedro.finance.models.Lancamento;
import com.lucasPedro.finance.models.Pessoa;
import com.lucasPedro.finance.models.TipoLancamento;
import com.lucasPedro.finance.repositories.CategoriaRepository;
import com.lucasPedro.finance.repositories.LancamentoRepository;
import com.lucasPedro.finance.repositories.PessoaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LancamentoService {

    private final LancamentoRepository lancamentoRepository;
    private final PessoaRepository pessoaRepository;
    private final CategoriaRepository categoriaRepository;

    public LancamentoService(LancamentoRepository lancamentoRepository, PessoaRepository pessoaRepository, CategoriaRepository categoriaRepository){
        this.lancamentoRepository = lancamentoRepository;
        this.pessoaRepository = pessoaRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Page<LancamentoDTO> getAll(Pageable pageable){
        return lancamentoRepository.findAll(pageable).map(LancamentoDTO::new);
    }

    public LancamentoDTO get(Long id){
        return lancamentoRepository.findById(id).map(LancamentoDTO::new).orElseThrow(() -> new LancamentoNotFound("nao foi encontrado lancamento"));
    }

    public Page<LancamentoDTO> getByPessoa(Pessoa pessoa, Pageable pageable){
        return lancamentoRepository.findByPessoa(pessoa, pageable).map(LancamentoDTO::new);
    }

    @Transactional
    public Lancamento create(CreateLancamentoRequest request){
        try {


            Categoria categoria = categoriaRepository.findById(request.categoria())
                    .orElseThrow(() -> new CategoriaNotFound("Categoria invalida"));

            Pessoa pessoa = pessoaRepository.findById(request.pessoa())
                    .orElseThrow(() -> new PessoaNotFound("Pessoa invalida"));

            Lancamento lancamento = new Lancamento();
            lancamento.setCategoria(categoria);
            lancamento.setPessoa(pessoa);
            lancamento.setDescricao(request.descricao());
            lancamento.setValor(request.valor());
            lancamento.setDataVencimento(request.dataVencimento());
            TipoLancamento tipo = TipoLancamento.valueOf(request.tipo());
            lancamento.setTipoLancamento(tipo);

            return lancamentoRepository.save(lancamento);
        }
        catch (IllegalArgumentException e){
            throw new TipoInvalido("tipo nao existe");
        }
    }


    public LancamentoDTO update(LancamentoDTO dto){
        Lancamento lancamento =lancamentoRepository.save(dto.lancamento());
        return new LancamentoDTO(lancamento);
    }


}
