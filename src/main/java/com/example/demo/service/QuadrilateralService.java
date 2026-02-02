package com.example.demo.service;

public class QuadrilateralService {
    public String definirSiEsCuadradoORectangulo(Quadrilateral quadrilateral){

        if (quadrilateral.h == quadrilateral.b){
            return "Es un cuadrado";
        } else {
            return "Es un rectángulo";
        }
    }
}
