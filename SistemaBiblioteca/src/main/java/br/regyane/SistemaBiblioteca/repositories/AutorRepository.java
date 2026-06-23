package br.regyane.SistemaBiblioteca.repositories;

import br.regyane.SistemaBiblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
}