package com.relacionamentoetabelas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relacionamentoetabelas.entity.Pessoa;

public interface PessoaRepository extends JpaRepository<Pessoa, Long>{

}