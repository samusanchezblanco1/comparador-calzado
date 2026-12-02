package com.samuel.comparador_calzado.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HolaController {

    public record Saludo(String mensaje, String autor) {
    }

    @GetMapping("/hola")
    public Saludo hola(@RequestParam(defaultValue = "Samuel") String nombre) {
        return new Saludo("Hola, " + nombre + ". La API funciona.", "comparador-calzado");
    }
}