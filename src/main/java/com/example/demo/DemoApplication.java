package com.example.demo;

import com.example.demo.service.Quadrilateral;
import com.example.demo.service.QuadrilateralService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(DemoApplication.class, args);

		Quadrilateral q1 = new Quadrilateral(4, 4);

		QuadrilateralService service = new QuadrilateralService();

		System.out.println(service.definirSiEsCuadradoORectangulo(q1));
	}



}
