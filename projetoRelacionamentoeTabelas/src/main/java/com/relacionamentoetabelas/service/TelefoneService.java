package com.relacionamentoetabelas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.relacionamentoetabelas.entity.Telefone;
import com.relacionamentoetabelas.repository.TelefoneRepository;

@Service
public class TelefoneService {
	final private TelefoneRepository telefoneRepository;

	public TelefoneService(TelefoneRepository telefoneRepository) {
			this.telefoneRepository = telefoneRepository;
		}

	public List<Telefone> buscarTodosTelefones() {
		return telefoneRepository.findAll();
	}

	public Telefone buscarTelefonesPorId(Long id) {
		Optional<Telefone> hospede = telefoneRepository.findById(id);
		return hospede.orElse(null);
	}

	public Telefone salvarTelefones(Telefone atTelefone) {
		return telefoneRepository.save(atTelefone);
	}

	public Telefone alterarTelefone(Long id, Telefone alterarT) {
		Optional<Telefone> existeTelefone = telefoneRepository.findById(id);
		if (existeTelefone.isPresent()) {
			Telefone telefone = existeTelefone.get();
			BeanUtils.copyProperties(alterarT, telefone, "id");
			return telefoneRepository.save(telefone);
		}
		return null;
	}

	public Boolean apagarTelefone(Long id) {
		Optional<Telefone> exeTelefone = telefoneRepository.findById(id);
		if (exeTelefone.isPresent()) {
			telefoneRepository.deleteById(id);
			return true;
		}
		return false;
	}
}