package com.marcio.gestaopessoasbd.controller;

import com.marcio.gestaopessoasbd.exceptions.RequisicaoInvalidaException;
import com.marcio.gestaopessoasbd.model.Pessoa;
import com.marcio.gestaopessoasbd.services.PessoaService;
import com.marcio.gestaopessoasbd.services.ValidaIdService;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService pessoaService;
    private final ValidaIdService validaIdService;

    public PessoaController(PessoaService pessoaService, ValidaIdService validaIdService) {
        this.pessoaService = pessoaService;
        this.validaIdService = validaIdService;
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa buscarPorId(@PathVariable(value = "id") String id) {
        if (!validaIdService.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }

        Long idBD = validaIdService.convertToLong(id);
        return pessoaService.buscarPorId(idBD);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Pessoa> buscarTodas() {
        return pessoaService.buscarTodas();
    }

    @PostMapping(
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa criar(@RequestBody Pessoa pessoa) {
        return pessoaService.criar(pessoa);
    }

    @PutMapping(
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Pessoa atualizar(@RequestBody Pessoa pessoa) {
        return pessoaService.atualizar(pessoa);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> deletar(@PathVariable(value = "id") String id) {
        if (!validaIdService.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }

        Long idBD = validaIdService.convertToLong(id);
        pessoaService.deletar(idBD);
        return ResponseEntity.noContent().build();
    }
}
