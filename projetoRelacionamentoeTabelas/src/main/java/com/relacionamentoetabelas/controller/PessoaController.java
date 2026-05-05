package com.relacionamentoetabelas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.relacionamentoetabelas.entity.Pessoa;
import com.relacionamentoetabelas.service.PessoaService;

@RestController
@RequestMapping ("/pessoa")
public class PessoaController {
	@Autowired
    private PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Pessoa> buscarPessoaId(@PathVariable Long id) {
        Pessoa pessoa = pessoaService.buscarPessoasPorId(id);
        if (pessoa != null) {
            return ResponseEntity.ok(pessoa);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Pessoa>> buscarTodosPessoa() {
        List<Pessoa> pessoas = pessoaService.buscarTodosPessoas();
        return ResponseEntity.ok(pessoas);
    }

 
    @PostMapping("/")
    public ResponseEntity<Pessoa> salvaPessoa(@RequestBody Pessoa pessoas) {
        Pessoa savePessoas = pessoaService.salvarPessoas(pessoas);
        return ResponseEntity.status(HttpStatus.CREATED).body(savePessoas);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<Pessoa> alteraPessoas(@PathVariable Long id, @RequestBody Pessoa pessoa) {
        Pessoa atualizaPessoa = pessoaService.alterarPessoa(id, pessoa);
        if (atualizaPessoa != null) {
            return ResponseEntity.ok(atualizaPessoa); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Pessoa> apagaPessoa(@PathVariable Long id) {
        boolean apagaPessoa = pessoaService.apagarPessoa(id);
        if (apagaPessoa) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}