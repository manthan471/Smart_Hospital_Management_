package com.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Student {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(nullable=false)
	private String name;
	@Column(unique=true)
	private String email;
	private String number;
	private double cgpa;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="Department_id")
	@JsonManagedReference
	Department department;
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JsonManagedReference
	List<Course> courselist;

	public Student() {
		super();
	}

	public Student(int id, String name, String email, String number, double cgpa, Department department,
			List<Course> courselist) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.number = number;
		this.cgpa = cgpa;
		this.department = department;
		this.courselist = courselist;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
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

	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	public double getCgpa() {
		return cgpa;
	}

	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public List<Course> getCourselist() {
		return courselist;
	}

	public void setCourselist(List<Course> courselist) {
		this.courselist = courselist;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
