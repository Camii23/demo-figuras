package com.example.demo.service;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class TrianguloServiceTest {

    TrianguloService testSubject = new TrianguloService();

    @Test
    void contarTriangulosEquilateros_shouldReturnTheRightNumberOfTrianglesWhenTheDataIsOk(){
        //GIVEN
        List<Triangle> triangles = List.of(new Triangle(3,3,3), new Triangle(2, 3, 2));
        Integer expected = 1;

        //WHEN
        Integer result = testSubject.contarTriangulosEquilateros(triangles);

        //THEN
        assertSame(expected, result);
    }

    @Test
    void contarTriangulosEquilateros_shouldReturnTheZeroNumberOfTrianglesWhenNoEquilateralTriangleIsPresent(){
        //GIVEN
        List<Triangle> triangles = List.of(new Triangle(3,1,3), new Triangle(2, 3, 2));
        Integer expected = 0;

        //WHEN
        Integer result = testSubject.contarTriangulosEquilateros(triangles);

        //THEN
        assertSame(expected, result);
    }

    //TODO; Add tests for definirTipoDeTriángulo()

}