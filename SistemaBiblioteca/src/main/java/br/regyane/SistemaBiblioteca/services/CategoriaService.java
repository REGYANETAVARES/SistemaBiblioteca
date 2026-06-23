package br.regyane.SistemaBiblioteca.services;

import br.regyane.SistemaBiblioteca.exceptions.ResourceNotFoundException;
import br.regyane.SistemaBiblioteca.model.Categoria;
import br.regyane.SistemaBiblioteca.repositories.CategoriaRepository;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    private Logger logger = Logger.getLogger(CategoriaService.class.getName());

    @Autowired
    private CategoriaRepository repository;

    public List<Categoria> buscarTodos() {
        logger.info("Buscando todas as categorias");
        return repository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        logger.info("Buscando categoria por ID: " + id);
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Categoria não encontrada. ID: " + id));
    }

    public Categoria criar(Categoria categoria) {
        logger.info("Criando nova categoria");
        return repository.save(categoria);
    }

    public Categoria atualizar(Long id, Categoria categoria) {
        logger.info("Atualizando categoria ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Categoria não encontrada. ID: " + id));
        entity.setNome(categoria.getNome());
        entity.setDescricao(categoria.getDescricao());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando categoria ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Categoria não encontrada. ID: " + id));
        repository.delete(entity);
    }
}