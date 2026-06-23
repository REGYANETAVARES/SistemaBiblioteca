package br.regyane.SistemaBiblioteca.repositories;

import br.regyane.SistemaBiblioteca.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}