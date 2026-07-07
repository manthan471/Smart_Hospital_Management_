package com.example.demo;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
public class HelloWorld {
	

    @GetMapping("/hello")
	public String hello() {
		System.out.println("Done");
		return "Hello World";
		
	}
	
	

}
