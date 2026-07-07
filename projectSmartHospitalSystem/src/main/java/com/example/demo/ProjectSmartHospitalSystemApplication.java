package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {"com.controller", "com.dao", "com.model","com.service","config"})
@EntityScan("com.model")
@EnableJpaRepositories("com.dao")
@EnableCaching
public class ProjectSmartHospitalSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectSmartHospitalSystemApplication.class, args);
	}

}
