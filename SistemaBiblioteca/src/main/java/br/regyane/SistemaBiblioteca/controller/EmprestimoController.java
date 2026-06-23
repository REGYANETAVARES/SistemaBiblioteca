package br.regyane.SistemaBiblioteca.controller;

import br.regyane.SistemaBiblioteca.model.Emprestimo;
import br.regyane.SistemaBiblioteca.services.EmprestimoService;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    @Autowired
    private EmprestimoService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Emprestimo> buscarTodos() {
        return service.buscarTodos();
    }

    @GetMapping(value = "/ativos", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Emprestimo> buscarAtivos() {
        return service.buscarAtivos();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Emprestimo buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Emprestimo> realizarEmprestimo(@RequestBody Map<String, Long> body) {
        Long livroId = body.get("livroId");
        Long membroId = body.get("membroId");
        Emprestimo emprestimo = service.realizarEmprestimo(livroId, membroId);
        return ResponseEntity.ok(emprestimo);
    }

    @PutMapping(value = "/{id}/devolver", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Emprestimo> realizarDevolucao(@PathVariable Long id) {
        Emprestimo emprestimo = service.realizarDevolucao(id);
        return ResponseEntity.ok(emprestimo);
    }
}