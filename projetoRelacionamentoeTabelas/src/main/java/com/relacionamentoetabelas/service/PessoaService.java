package com.relacionamentoetabelas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.relacionamentoetabelas.entity.Pessoa;
import com.relacionamentoetabelas.repository.PessoaRepository;

@Service
public class PessoaService {
	final private PessoaRepository pessoaRepository;

	public PessoaService(PessoaRepository pessoaRepository) {
			this.pessoaRepository = pessoaRepository;
		}

	public List<Pessoa> buscarTodosPessoas() {
		return pessoaRepository.findAll();
	}

	public Pessoa buscarPessoasPorId(Long id) {
		Optional<Pessoa> hospede = pessoaRepository.findById(id);
		return hospede.orElse(null);
	}

	public Pessoa salvarPessoas(Pessoa atPessoa) {
		return pessoaRepository.save(atPessoa);
	}

	public Pessoa alterarPessoa(Long id, Pessoa alterarP) {
		Optional<Pessoa> existePessoa = pessoaRepository.findById(id);
		if (existePessoa.isPresent()) {
			Pessoa pessoa = existePessoa.get();
			BeanUtils.copyProperties(alterarP, pessoa, "id");
			return pessoaRepository.save(pessoa);
		}
		return null;
	}

	public Boolean apagarPessoa(Long id) {
		Optional<Pessoa> exePessoa = pessoaRepository.findById(id);
		if (exePessoa.isPresent()) {
			pessoaRepository.deleteById(id);
			return true;
		}
		return false;
	}
}