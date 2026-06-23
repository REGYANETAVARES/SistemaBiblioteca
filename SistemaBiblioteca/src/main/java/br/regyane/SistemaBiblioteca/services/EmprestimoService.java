package br.regyane.SistemaBiblioteca.services;

import br.regyane.SistemaBiblioteca.exceptions.RegraDeNegocioException;
import br.regyane.SistemaBiblioteca.exceptions.ResourceNotFoundException;
import br.regyane.SistemaBiblioteca.model.Emprestimo;
import br.regyane.SistemaBiblioteca.model.Livro;
import br.regyane.SistemaBiblioteca.model.Membro;
import br.regyane.SistemaBiblioteca.model.StatusLivro;
import br.regyane.SistemaBiblioteca.repositories.EmprestimoRepository;
import br.regyane.SistemaBiblioteca.repositories.LivroRepository;
import br.regyane.SistemaBiblioteca.repositories.MembroRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmprestimoService {

    private Logger logger = Logger.getLogger(EmprestimoService.class.getName());

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private MembroRepository membroRepository;

    public Emprestimo realizarEmprestimo(Long livroId, Long membroId) {
        logger.info("Realizando empréstimo - Livro ID: " + livroId + " Membro ID: " + membroId);

        Livro livro = livroRepository.findById(livroId).orElseThrow(
            () -> new ResourceNotFoundException("Livro não encontrado. ID: " + livroId));

        Membro membro = membroRepository.findById(membroId).orElseThrow(
            () -> new ResourceNotFoundException("Membro não encontrado. ID: " + membroId));

        if (livro.getStatus() != StatusLivro.DISPONIVEL) {
            throw new RegraDeNegocioException("Livro não está disponível para empréstimo. ID: " + livroId);
        }

        List<Emprestimo> emprestimosAtivos = emprestimoRepository
            .findByMembroAndDataDevolucaoIsNull(membro);

        if (emprestimosAtivos.size() >= 3) {
            throw new RegraDeNegocioException(
                "Membro atingiu o limite de 3 empréstimos ativos. Membro ID: " + membroId);
        }

        livro.setStatus(StatusLivro.EMPRESTADO);
        livroRepository.save(livro);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setLivro(livro);
        emprestimo.setMembro(membro);
        emprestimo.setDataEmprestimo(LocalDate.now());

        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo realizarDevolucao(Long emprestimoId) {
        logger.info("Realizando devolução - Empréstimo ID: " + emprestimoId);

        Emprestimo emprestimo = emprestimoRepository.findById(emprestimoId).orElseThrow(
            () -> new ResourceNotFoundException("Empréstimo não encontrado. ID: " + emprestimoId));

        if (emprestimo.getDataDevolucao() != null) {
            throw new RegraDeNegocioException("Empréstimo já foi devolvido. ID: " + emprestimoId);
        }

        emprestimo.setDataDevolucao(LocalDate.now());
        emprestimoRepository.save(emprestimo);

        Livro livro = emprestimo.getLivro();
        livro.setStatus(StatusLivro.DISPONIVEL);
        livroRepository.save(livro);

        return emprestimo;
    }

    public List<Emprestimo> buscarAtivos() {
        logger.info("Buscando empréstimos ativos");
        return emprestimoRepository.findByDataDevolucaoIsNull();
    }

    public List<Emprestimo> buscarTodos() {
        logger.info("Buscando todos os empréstimos");
        return emprestimoRepository.findAll();
    }

    public Emprestimo buscarPorId(Long id) {
        logger.info("Buscando empréstimo por ID: " + id);
        return emprestimoRepository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Empréstimo não encontrado. ID: " + id));
    }
}