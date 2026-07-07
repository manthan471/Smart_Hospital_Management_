package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.User;
import com.service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/user/add")
	public void addUser(@RequestBody User user) {
		userService.addUser(user);
		
	}
	
	@GetMapping("/user/getAll")
	public List<User> getUser() {
		return userService.getAllUser();
		
	}

    @GetMapping("/user/getById/{id}")
  
    public User getById(@PathVariable String id) {
    	
    	   System.out.println("CONTROLLER HIT");
    	return userService.getById(id);
    	
    }
    
  

}
