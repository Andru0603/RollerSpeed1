package com.rollerspeed.rollerspeed.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    @GetMapping("/listar")
    public String listarEstudiantes() {
        return "estudiantes/lista"; // Buscará en templates/estudiantes/
    }
}