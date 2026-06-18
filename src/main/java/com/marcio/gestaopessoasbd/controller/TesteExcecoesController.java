package com.marcio.gestaopessoasbd.controller;

import com.marcio.gestaopessoasbd.exceptions.AcessoNaoAutorizadoException;
import com.marcio.gestaopessoasbd.exceptions.RequisicaoInvalidaException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste")
public class TesteExcecoesController {

    @GetMapping("/int/{v1}")
    public String testarErroInterno(@PathVariable(value = "v1") String v1) {
        if ("e".equalsIgnoreCase(v1)) {
            throw new RuntimeException("Mensagem: Erro interno");
        }
        return v1;
    }

    @GetMapping("/bad/{v1}")
    public String testarBadRequest(@PathVariable(value = "v1") String v1) {
        if ("b".equalsIgnoreCase(v1)) {
            throw new RequisicaoInvalidaException("Mensagem: Bad Request");
        }
        return v1;
    }

    @GetMapping("/nao/{v1}")
    public String testarNaoAutorizado(@PathVariable(value = "v1") String v1) {
        if ("n".equalsIgnoreCase(v1)) {
            throw new AcessoNaoAutorizadoException("Mensagem: Unauthorized");
        }
        return v1;
    }
}
