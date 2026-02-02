package com.example.demo.service;

import java.util.List;

public class TrianguloService {
    public String definirTipoDeTriángulo (int lado1, int lado2, int lado3) {
        if (lado1 == lado2 && lado2 == lado3){
            return "Equilatero";
        } else if (lado1 != lado2 && lado2 != lado3 && lado3 != lado1) {
            return "Escaleno";
        } else {
            return "Isoceles";
        }
    }

    public Integer contarTriangulosEquilateros (List<Triangle> triangulos){

        Integer triangulosEquilatero = 0;
        for (Triangle t : triangulos){
            if (t.lado1 == t.lado2 && t.lado3 == t.lado1){
                triangulosEquilatero = triangulosEquilatero + 1;
            }
        }
        return triangulosEquilatero;
    }
}
