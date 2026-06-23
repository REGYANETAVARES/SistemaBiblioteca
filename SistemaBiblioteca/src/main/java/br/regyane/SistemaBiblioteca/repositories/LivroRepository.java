package br.regyane.SistemaBiblioteca.repositories;

import br.regyane.SistemaBiblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
}