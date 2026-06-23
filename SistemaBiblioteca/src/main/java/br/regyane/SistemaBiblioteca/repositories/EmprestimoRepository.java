package br.regyane.SistemaBiblioteca.repositories;

import br.regyane.SistemaBiblioteca.model.Emprestimo;
import br.regyane.SistemaBiblioteca.model.Livro;
import br.regyane.SistemaBiblioteca.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    
    List<Emprestimo> findByMembroAndDataDevolucaoIsNull(Membro membro);
    
    List<Emprestimo> findByLivroAndDataDevolucaoIsNull(Livro livro);
    
    List<Emprestimo> findByDataDevolucaoIsNull();
}