package com.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.model.Insurance;
import com.model.User;

public interface UserRepository extends JpaRepository<User,Long>{
	
	public User findByUsername(String username);
	

}
