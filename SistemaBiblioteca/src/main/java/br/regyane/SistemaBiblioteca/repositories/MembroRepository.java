package br.regyane.SistemaBiblioteca.repositories;

import br.regyane.SistemaBiblioteca.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroRepository extends JpaRepository<Membro, Long> {
}