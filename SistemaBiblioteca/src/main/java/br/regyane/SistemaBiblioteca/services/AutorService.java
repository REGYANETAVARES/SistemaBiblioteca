package br.regyane.SistemaBiblioteca.services;

import br.regyane.SistemaBiblioteca.exceptions.ResourceNotFoundException;
import br.regyane.SistemaBiblioteca.model.Autor;
import br.regyane.SistemaBiblioteca.repositories.AutorRepository;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AutorService {

    private Logger logger = Logger.getLogger(AutorService.class.getName());

    @Autowired
    private AutorRepository repository;

    public List<Autor> buscarTodos() {
        logger.info("Buscando todos os autores");
        return repository.findAll();
    }

    public Autor buscarPorId(Long id) {
        logger.info("Buscando autor por ID: " + id);
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Autor não encontrado. ID: " + id));
    }

    public Autor criar(Autor autor) {
        logger.info("Criando novo autor");
        return repository.save(autor);
    }

    public Autor atualizar(Long id, Autor autor) {
        logger.info("Atualizando autor ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Autor não encontrado. ID: " + id));
        entity.setNome(autor.getNome());
        entity.setNacionalidade(autor.getNacionalidade());
        entity.setDataNascimento(autor.getDataNascimento());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando autor ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Autor não encontrado. ID: " + id));
        repository.delete(entity);
    }
}