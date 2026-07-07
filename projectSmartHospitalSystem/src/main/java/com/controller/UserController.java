package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.User;
import com.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userservice;
	
	
	
	
	@PostMapping("/user/add")
	public void add(@RequestBody User user) {
		
		userservice.addUser(user);
		
		
	}
	
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		
		return userservice.verify(user);
		
	}
	
	
	

}
