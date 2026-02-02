package com.example.demo.controller;

import com.example.demo.service.Quadrilateral;
import com.example.demo.service.QuadrilateralService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class QuadrilateralController {
    private QuadrilateralService quadrilateralService = new QuadrilateralService();

    @GetMapping ("/quadrilateral")
    public String definirQuadrilatero (@RequestParam int b, @RequestParam int h){
        Quadrilateral quadrilateral = new Quadrilateral(b,h);
        return quadrilateralService.definirSiEsCuadradoORectangulo(quadrilateral);
    }
}
