package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.dao.UserRepository;
import com.model.User;

@Service
public class UserService {
	
	@Autowired
	private UserRepository userrepo;
	
	@Autowired
	private AuthenticationManager authmanager;
	
	@Autowired
	private JwtService jwtservice;
	
	
	
	private BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);
	
	
	
	public void addUser(User user) {
		
		user.setPassword(bcrypt.encode(user.getPassword()));
		
		
		
		userrepo.save(user);
		
		
	}



	public String verify(User user) {
	    
	        Authentication authentication = authmanager.authenticate(
	            new UsernamePasswordAuthenticationToken(
	                user.getUsername(), user.getPassword()));
	        
	        
	        if(authentication.isAuthenticated()) 
	        	return jwtservice.generateToken(user.getUsername());
	        
	        	
	        	return "FAIL";
	        

	   
}



	


	
	
}
