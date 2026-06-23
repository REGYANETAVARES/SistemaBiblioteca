package br.regyane.SistemaBiblioteca.services;

import br.regyane.SistemaBiblioteca.exceptions.ResourceNotFoundException;
import br.regyane.SistemaBiblioteca.model.Livro;
import br.regyane.SistemaBiblioteca.repositories.LivroRepository;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    private Logger logger = Logger.getLogger(LivroService.class.getName());

    @Autowired
    private LivroRepository repository;

    public List<Livro> buscarTodos() {
        logger.info("Buscando todos os livros");
        return repository.findAll();
    }

    public Livro buscarPorId(Long id) {
        logger.info("Buscando livro por ID: " + id);
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Livro não encontrado. ID: " + id));
    }

    public Livro criar(Livro livro) {
        logger.info("Criando novo livro");
        return repository.save(livro);
    }

    public Livro atualizar(Long id, Livro livro) {
        logger.info("Atualizando livro ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Livro não encontrado. ID: " + id));
        entity.setTitulo(livro.getTitulo());
        entity.setIsbn(livro.getIsbn());
        entity.setAnoPublicacao(livro.getAnoPublicacao());
        entity.setStatus(livro.getStatus());
        entity.setAutor(livro.getAutor());
        entity.setCategoria(livro.getCategoria());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando livro ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Livro não encontrado. ID: " + id));
        repository.delete(entity);
    }
}