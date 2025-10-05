package com.rivera.crud_spring.controller;

import com.rivera.crud_spring.model.entities.Curso;
import com.rivera.crud_spring.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CursoController {

    @Autowired
    private CursoService cursoService;

    // Mostrar lista de cursos
    @GetMapping({"/", "/listar"})
    public String listarCursos(Model model) {
        List<Curso> cursos = cursoService.encontrarTodosLosCursos();
        model.addAttribute("cursos", cursos);
        return "listar";
    }

    // Mostrar formulario para crear nuevo curso
    @GetMapping("/form")
    public String mostrarFormularioCrear(Model model) {
        Curso curso = new Curso();
        model.addAttribute("curso", curso);
        model.addAttribute("titulo", "Crear Curso");
        return "form";
    }

    // Mostrar formulario para editar curso existente
    @GetMapping("/form/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Curso curso = cursoService.encontrarPorIdCurso(id);
        if (curso == null) {
            return "redirect:/listar";
        }
        model.addAttribute("curso", curso);
        model.addAttribute("titulo", "Editar Curso");
        return "form";
    }

    // Guardar curso (crear o actualizar)
    @PostMapping("/form")
    public String guardarCurso(Curso curso) {
        cursoService.guardarCurso(curso);
        return "redirect:/listar";
    }

    // Eliminar curso
    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminarCurso(id);
        return "redirect:/listar";
    }
}