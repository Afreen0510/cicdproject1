package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.example.demo", "com.klu.controller"})
public class Cicdproject1Application {

	public static void main(String[] args) {
		SpringApplication.run(Cicdproject1Application.class, args);
	}
}

