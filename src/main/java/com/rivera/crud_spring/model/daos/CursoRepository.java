package com.rivera.crud_spring.model.daos;

import com.rivera.crud_spring.model.entities.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
