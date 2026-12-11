package com.adevi.repository;

import com.adevi.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    boolean existsByLinkAfiliado(String linkAfiliado);

    Optional<Curso> findByLinkAfiliado(String linkAfiliado);
}
