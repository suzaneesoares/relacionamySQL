package com.projetoRelacionalMYSQL.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetoRelacionalMYSQL.entity.Aluno;
import com.projetoRelacionalMYSQL.repository.AlunoRepository;

@Service
public class AlunoService {
	final private AlunoRepository alunoRepository;

	public AlunoService(AlunoRepository alunoRepository) {
			this.alunoRepository = alunoRepository;
		}

	public List<Aluno> buscarTodosAlunos() {
		return alunoRepository.findAll();
	}

	public Aluno buscarAlunosPorId(Long id) {
		Optional<Aluno> hospede = alunoRepository.findById(id);
		return hospede.orElse(null);
	}

	public Aluno salvarAlunos(Aluno atAluno) {
		return alunoRepository.save(atAluno);
	}

	public Aluno alterarAluno(Long id, Aluno alterarA) {
		Optional<Aluno> existeAluno = alunoRepository.findById(id);
		if (existeAluno.isPresent()) {
			Aluno aluno = existeAluno.get();
			BeanUtils.copyProperties(alterarA, aluno, "id");
			return alunoRepository.save(aluno);
		}
		return null;
	}

	public Boolean apagarAluno(Long id) {
		Optional<Aluno> exeAluno = alunoRepository.findById(id);
		if (exeAluno.isPresent()) {
			alunoRepository.deleteById(id);
			return true;
		}
		return false;
	}
	public List<Aluno>buscarAlunosPorCidade(String cidade){
		return alunoRepository.findByCidade(cidade);
	}
}