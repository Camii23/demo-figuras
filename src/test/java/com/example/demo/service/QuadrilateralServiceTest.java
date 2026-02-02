package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuadrilateralServiceTest {

    QuadrilateralService testQuadrilateral = new QuadrilateralService();

        @Test
        void deberiaSerCuadradoCuandoBaseYAlturaSonIguaLes(){

            //GIVEN
            Quadrilateral quadrilateral = new Quadrilateral(8, 8);
            String expected = "Es un cuadrado";

            //WHEN
            String result = testQuadrilateral.definirSiEsCuadradoORectangulo(quadrilateral);

            //THEN
            assertSame(expected, result);
        }

        @Test
        void deberiaSerRectanguloCuandoBaseYAlturaSonDiferentes(){

            Quadrilateral quadrilateral = new Quadrilateral(5, 7);
            String expected = "Es un rectángulo";

            String result = testQuadrilateral.definirSiEsCuadradoORectangulo(quadrilateral);

            assertSame(expected, result);
        }
}