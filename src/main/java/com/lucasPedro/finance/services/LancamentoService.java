package com.lucasPedro.finance.services;

import com.lucasPedro.finance.dtos.CreateLancamentoRequest;
import com.lucasPedro.finance.dtos.LancamentoDTO;
import com.lucasPedro.finance.dtos.LancamentoUpdateDTO;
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
import jakarta.validation.Valid;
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


    public LancamentoDTO update(LancamentoUpdateDTO dto, Long id){

        Lancamento lancamento = lancamentoRepository.findById(id)
                .orElseThrow(() -> new LancamentoNotFound("lancamento nao encontrado"));
        Categoria categoria = categoriaRepository.findById(dto.categoria())
                .orElseThrow(() -> new CategoriaNotFound("Categoria nao encontrada"));
        Pessoa pessoa = pessoaRepository.findById(dto.pessoa())
                .orElseThrow(()-> new PessoaNotFound("pessoa nao encontrada"));

        lancamento.setCategoria(categoria);
        lancamento.setTipoLancamento(dto.tipo());
        lancamento.setDataVencimento(dto.dataVencimento());
        lancamento.setValor(dto.valor());
        lancamento.setDataPagamento(dto.dataPagamento());
        lancamento.setDescricao(dto.descricao());
        lancamento.setObservacao(dto.observacao());
        lancamento.setPessoa(pessoa);
        Lancamento lancamentoAtualizado = lancamentoRepository.save(lancamento);
        return new LancamentoDTO(lancamentoAtualizado);
    }

    public void delete(Long id){
        lancamentoRepository.deleteById(id);
    }


}
