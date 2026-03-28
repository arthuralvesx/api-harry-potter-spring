package com.apiHarryPotter.apiHarryPotter.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.apiHarryPotter.apiHarryPotter.Service.PersonagemService;
import com.apiHarryPotter.apiHarryPotter.Model.Personagem;


@RestController
public class PersonagemController {

    private final PersonagemService service;

    public PersonagemController(PersonagemService service) {
        this.service = service;
    }

    @GetMapping("api/personagens/harryPotter")
    public List<Personagem> getPersonagens() {
        return service.listarPersonagens();
    }
    
    @GetMapping("api/personagens/busca/nome")
    public ResponseEntity<Personagem> buscarPorNome(@RequestParam String nome) {
        Personagem personagem = service.buscarPorNome(nome);
        if (personagem == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(personagem);
    }
}
