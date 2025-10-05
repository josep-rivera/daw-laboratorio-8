package com.rivera.crud_spring.services;

import com.rivera.crud_spring.model.entities.Curso;
import java.util.List;

public interface CursoService {
    List<Curso> encontrarTodosLosCursos();
    Curso encontrarPorIdCurso(Long id);   // Usa Long
    void guardarCurso(Curso curso);
    void eliminarCurso(Long id);          // Usa Long
}
