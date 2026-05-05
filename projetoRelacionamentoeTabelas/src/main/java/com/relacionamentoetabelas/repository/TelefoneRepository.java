package com.relacionamentoetabelas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.relacionamentoetabelas.entity.Telefone;

public interface TelefoneRepository extends JpaRepository<Telefone, Long>{

}