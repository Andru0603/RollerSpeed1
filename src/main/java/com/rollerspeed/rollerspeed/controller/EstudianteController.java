package com.rollerspeed.rollerspeed.controller;

import com.rollerspeed.rollerspeed.model.Estudiante;
import com.rollerspeed.rollerspeed.service.IEstudianteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/estudiantes")
@Tag(name = "Gestión de Estudiantes", description = "Operaciones CRUD para los alumnos")
public class EstudianteController {

    @Autowired
    private IEstudianteService estudianteService;

    @Operation(summary = "Listar estudiantes", description = "Obtiene la vista con la lista de todos los estudiantes registrados")
    @GetMapping("/listar")
    public String listarEstudiantes(Model model) {
        model.addAttribute("estudiantes", estudianteService.listarTodos());
        return "estudiantes/lista";
    }

    @Operation(summary = "Guardar estudiante", description = "Guarda un nuevo estudiante en la base de datos")
    @PostMapping("/guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {
        estudianteService.guardar(estudiante);
        return "redirect:/estudiantes/listar";
    }
    
    
}