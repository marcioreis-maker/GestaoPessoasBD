package com.marcio.gestaopessoasbd.services;

import com.marcio.gestaopessoasbd.exceptions.RequisicaoInvalidaException;
import com.marcio.gestaopessoasbd.exceptions.ResourceNotFoundException;
import com.marcio.gestaopessoasbd.model.Pessoa;
import com.marcio.gestaopessoasbd.repositories.PessoaRepository;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.stereotype.Service;

@Service
public class PessoaService {

    private final Logger logger = Logger.getLogger(PessoaService.class.getName());
    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    public Pessoa buscarPorId(Long id) {
        logger.info("Procurando uma pessoa");

        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Pessoa> buscarTodas() {
        logger.info("Buscando uma lista de pessoas");

        return repository.findAll();
    }

    public Pessoa criar(Pessoa pessoa) {
        logger.info("Criando uma nova entidade na base de dados");
        validarPessoa(pessoa);

        pessoa.setId(null);
        return repository.save(pessoa);
    }

    public Pessoa atualizar(Pessoa pessoa) {
        logger.info("Atualizando entidade na base de dados");
        validarPessoa(pessoa);

        if (pessoa.getId() == null) {
            throw new RequisicaoInvalidaException("Informe o id da pessoa para atualizar");
        }

        var entity = repository.findById(pessoa.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));

        entity.setNome(pessoa.getNome());
        entity.setSobrenome(pessoa.getSobrenome());
        entity.setEndereco(pessoa.getEndereco());
        entity.setGenero(pessoa.getGenero());

        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Removendo entidade na base de dados ID: " + id);

        var entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));

        repository.delete(entity);
    }

    private void validarPessoa(Pessoa pessoa) {
        if (pessoa == null) {
            throw new RequisicaoInvalidaException("Dados da pessoa nao informados");
        }
        if (pessoa.getNome() == null || pessoa.getNome().isBlank()) {
            throw new RequisicaoInvalidaException("Nome e obrigatorio");
        }
        if (pessoa.getSobrenome() == null || pessoa.getSobrenome().isBlank()) {
            throw new RequisicaoInvalidaException("Sobrenome e obrigatorio");
        }
    }
}
