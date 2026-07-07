package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.model.Student;
import com.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	StudentService studentservice;
	
	
	@PostMapping("/add/student")
	public void create(@RequestBody Student student) {
		studentservice.createStudent(student);
	}
	
	@GetMapping("/get/student")
	public List<Student> get(){
		return studentservice.get();
		
	}
	
	@GetMapping("/get/student/{id}")
	public Student getById(@PathVariable int id) {
	
		Student student = studentservice.getById(id);
		
		return student;
	}
	
	@DeleteMapping("/delete/student/{id}")
	public void deleteStudent(@PathVariable int id) {
		
		studentservice.delete(id);
		
	}
	
	@PutMapping("/update/student/{id}")
	public Student update(@PathVariable int id,@RequestBody Student student) {
		
		return studentservice.update(id, student);
		
		
	}
}
