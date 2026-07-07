package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.controller", "com.dao", "com.model","com.service"})
@EntityScan("com.model")
@EnableJpaRepositories("com.dao")
public class ProjectJwtAuthenticationAuthorizationApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectJwtAuthenticationAuthorizationApplication.class, args);
	}

}
