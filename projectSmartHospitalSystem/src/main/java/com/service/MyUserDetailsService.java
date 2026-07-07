package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Exception.UserNotFoundException;
import com.dao.UserRepository;
import com.model.User;

@Service
public class MyUserDetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepository userrepo;
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user1 = userrepo.findByUsername(username);
		
		if(user1==null) {
			throw new UserNotFoundException("User Not Found");
			
		}
		
		return new UserPrinciple(user1);
		
		
	}

	
	
}
