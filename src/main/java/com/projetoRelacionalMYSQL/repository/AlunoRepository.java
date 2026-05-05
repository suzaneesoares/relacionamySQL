package com.projetoRelacionalMYSQL.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoRelacionalMYSQL.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
	List<Aluno> findByCidade(String cidade);

}
