package br.regyane.SistemaBiblioteca.services;

import br.regyane.SistemaBiblioteca.exceptions.ResourceNotFoundException;
import br.regyane.SistemaBiblioteca.model.Membro;
import br.regyane.SistemaBiblioteca.repositories.MembroRepository;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MembroService {

    private Logger logger = Logger.getLogger(MembroService.class.getName());

    @Autowired
    private MembroRepository repository;

    public List<Membro> buscarTodos() {
        logger.info("Buscando todos os membros");
        return repository.findAll();
    }

    public Membro buscarPorId(Long id) {
        logger.info("Buscando membro por ID: " + id);
        return repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Membro não encontrado. ID: " + id));
    }

    public Membro criar(Membro membro) {
        logger.info("Criando novo membro");
        return repository.save(membro);
    }

    public Membro atualizar(Long id, Membro membro) {
        logger.info("Atualizando membro ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Membro não encontrado. ID: " + id));
        entity.setNome(membro.getNome());
        entity.setEndereco(membro.getEndereco());
        entity.setTelefone(membro.getTelefone());
        entity.setDataCadastro(membro.getDataCadastro());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando membro ID: " + id);
        var entity = repository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Membro não encontrado. ID: " + id));
        repository.delete(entity);
    }
}