package com.example.demo.service;

public class Triangle {

    public Integer lado1;
    public Integer lado2;
    public Integer lado3;

    public Triangle(Integer lado1, Integer lado2, Integer lado3){
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public Triangle(){
        this(0, 0, 0);
    }

}
