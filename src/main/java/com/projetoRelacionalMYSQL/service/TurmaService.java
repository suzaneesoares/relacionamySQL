package com.projetoRelacionalMYSQL.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.projetoRelacionalMYSQL.entity.Turma;
import com.projetoRelacionalMYSQL.repository.TurmaRepository;

@Service
	public class TurmaService {
		final private TurmaRepository turmaRepository;

		public TurmaService(TurmaRepository turmaRepository) {
				this.turmaRepository = turmaRepository;
			}

		public List<Turma> buscarTodosTurmas() {
			return turmaRepository.findAll();
		}

		public Turma buscarTurmasPorId(Long id) {
			Optional<Turma> hospede = turmaRepository.findById(id);
			return hospede.orElse(null);
		}

		public Turma salvarTurmas(Turma atTurma) {
			return turmaRepository.save(atTurma);
		}

		public Turma alterarTurma(Long id, Turma alterarT) {
			Optional<Turma> existeTurma = turmaRepository.findById(id);
			if (existeTurma.isPresent()) {
				Turma turma = existeTurma.get();
				BeanUtils.copyProperties(alterarT, turma, "id");
				return turmaRepository.save(turma);
			}
			return null;
		}

		public Boolean apagarTurma(Long id) {
			Optional<Turma> exeTurma = turmaRepository.findById(id);
			if (exeTurma.isPresent()) {
				turmaRepository.deleteById(id);
				return true;
			}
			return false;
		}
	}

