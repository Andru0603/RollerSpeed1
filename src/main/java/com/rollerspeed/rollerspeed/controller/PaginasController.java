package com.rollerspeed.rollerspeed.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginasController {

    @GetMapping("/")
    public String home() {
        return "index"; // Página de inicio
    }

    @GetMapping("/mision")
    public String mision() {
        return "institucional"; // Usaremos una sola vista para Misión, Visión y Valores
    }

    @GetMapping("/servicios")
    public String servicios() {
        return "servicios";
    }

    @GetMapping("/eventos")
    public String eventos() {
        return "eventos";
    }
}