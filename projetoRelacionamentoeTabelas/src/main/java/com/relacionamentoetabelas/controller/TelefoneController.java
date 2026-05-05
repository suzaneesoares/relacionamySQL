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

import com.relacionamentoetabelas.entity.Telefone;
import com.relacionamentoetabelas.service.TelefoneService;

@RestController
@RequestMapping ("/telefone")
public class TelefoneController {
	@Autowired
    private TelefoneService telefoneService;

    public TelefoneController(TelefoneService telefoneService) {
        this.telefoneService = telefoneService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Telefone> buscarTelefoneId(@PathVariable Long id) {
        Telefone telefone = telefoneService.buscarTelefonesPorId(id);
        if (telefone != null) {
            return ResponseEntity.ok(telefone);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Telefone>> buscarTodosTelefone() {
        List<Telefone> telefones = telefoneService.buscarTodosTelefones();
        return ResponseEntity.ok(telefones);
    }

 
    @PostMapping("/")
    public ResponseEntity<Telefone> salvaTelefone(@RequestBody Telefone telefones) {
        Telefone saveTelefones = telefoneService.salvarTelefones(telefones);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveTelefones);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<Telefone> alteraTelefones(@PathVariable Long id, @RequestBody Telefone telefone) {
        Telefone atualizaTelefone = telefoneService.alterarTelefone(id, telefone);
        if (atualizaTelefone != null) {
            return ResponseEntity.ok(atualizaTelefone); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Telefone> apagaTelefone(@PathVariable Long id) {
        boolean apagaTelefone = telefoneService.apagarTelefone(id);
        if (apagaTelefone) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}