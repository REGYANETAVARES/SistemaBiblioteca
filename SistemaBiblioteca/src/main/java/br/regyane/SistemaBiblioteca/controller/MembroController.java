package br.regyane.SistemaBiblioteca.controller;

import br.regyane.SistemaBiblioteca.model.Membro;
import br.regyane.SistemaBiblioteca.services.MembroService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/membros")
public class MembroController {

    @Autowired
    private MembroService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Membro> buscarTodos() {
        return service.buscarTodos();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Membro buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Membro criar(@RequestBody Membro membro) {
        return service.criar(membro);
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Membro atualizar(@PathVariable Long id, @RequestBody Membro membro) {
        return service.atualizar(id, membro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}