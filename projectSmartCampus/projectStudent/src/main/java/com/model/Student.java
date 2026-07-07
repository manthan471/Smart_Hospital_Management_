package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
public class Student {
	
	@Id
	private long id;
	private String name;
	private String email;
	

	
	public Student() {
		super();
	}
	
	
	public Student(long id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}


	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
}
