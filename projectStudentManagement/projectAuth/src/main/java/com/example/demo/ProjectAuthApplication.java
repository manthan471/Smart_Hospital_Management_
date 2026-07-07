package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com")
public class ProjectAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectAuthApplication.class, args);
	}

}
