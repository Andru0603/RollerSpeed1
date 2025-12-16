package com.rollerspeed.rollerspeed.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/registro") // Prefijo para todas las rutas de este controlador
public class RegistroController {

    @GetMapping("/estudiante")
    public String registroEstudiante() {
        return "registro/form-estudiante"; // Buscará en templates/registro/
    }

    @GetMapping("/instructor")
    public String registroInstructor() {
        return "registro/form-instructor";
    }
}