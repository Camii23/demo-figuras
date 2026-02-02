package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.service.TrianguloService;
import com.example.demo.service.Triangle;

import java.util.List;

@RestController
public class TrianguloController {
    private TrianguloService trianguloService = new TrianguloService();

    @GetMapping("/saludo")
    public String enviarSaludo (@RequestParam String mensaje){

        return mensaje.toUpperCase();
    }

    @GetMapping("/triangulo")
    public String clasificarTrianguloAcordeASusLados (@RequestParam Double lado1, @RequestParam Double lado2, @RequestParam Double lado3){
        return trianguloService.definirTipoDeTriángulo(lado1.intValue(), lado2.intValue(), lado3.intValue());
    }

    @PostMapping("triangulo/equilateros")
    public Integer contarCuantosTriangulosSonEquilateros (@RequestBody List<Triangle> triangles){
        Integer serviceResult = trianguloService.contarTriangulosEquilateros(triangles);
        return serviceResult;
    }


}
