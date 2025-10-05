package com.rivera.crud_spring.services;

import com.rivera.crud_spring.model.daos.CursoRepository;
import com.rivera.crud_spring.model.entities.Curso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository dao;

    @Override
    public List<Curso> encontrarTodosLosCursos() {
        // Devuelve todos los cursos de la base de datos
        return (List<Curso>) dao.findAll();
    }

    @Override
    public Curso encontrarPorIdCurso(Long id) {
        // Busca un curso por su ID
        Optional<Curso> optionalCurso = dao.findById(id);
        return optionalCurso.orElse(null); // Devuelve null si no existe
    }

    @Override
    public void guardarCurso(Curso curso) {
        // Inserta o actualiza un curso
        dao.save(curso);
    }

    @Override
    public void eliminarCurso(Long id) {
        // Elimina el curso por ID
        dao.deleteById(id);
    }
}
