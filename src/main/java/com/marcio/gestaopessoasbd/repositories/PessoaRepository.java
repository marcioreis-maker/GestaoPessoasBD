package com.marcio.gestaopessoasbd.repositories;

import com.marcio.gestaopessoasbd.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
