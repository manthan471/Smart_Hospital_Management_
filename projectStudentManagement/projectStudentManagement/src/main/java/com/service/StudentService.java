//package com.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.RequestBody;
//
//import com.dao.CourseRepository;
//import com.dao.DepartmentRepository;
//import com.dao.StudentRepository;
//import com.model.Course;
//import com.model.Department;
//import com.model.Student;
//
//@Service
//public class StudentService {
//	@Autowired
//	StudentRepository sturepo;
//	
//	@Autowired
//	DepartmentRepository deptrepo;
//	
//	@Autowired
//	CourseRepository courserepo;
//	
//	
//	//create
//	public void createStudent(Student student) {
//		
//	   
//		
//		
//		 Department dept = student.getDepartment();
//	        if (dept != null) {
//	            deptrepo.save(dept);
//	        }
//
//	        // Save Courses
//	        if (student.getCourselist() != null) {
//	            for (Course c : student.getCourselist()) {
//	                courserepo.save(c);
//	            }
//	        }
//
//	     sturepo.save(student);
//	     
//		
//		
//	}
//	
//	//getall
//	public List<Student> get(){
//		
//		return sturepo.findAll();
//		
//		
//		
//	}
//	
//	//getById
//	public Student getById(int id) {
//		
//		Student student = sturepo.findById(id).orElseThrow(()-> new RuntimeException("student not found "));
//		
//		return student;
//		
//	}
//	
//	//delete
//	public void delete(int id) {
//		Student student  = sturepo.findById(id).orElseThrow(()-> new RuntimeException("student not found"));
//		
//		sturepo.delete(student);
//	}
//	
//	//update
//	public Student update(int id,Student student) {
//		
//		
//		Student student1 = sturepo.findById(id).orElseThrow(()-> new RuntimeException("student not found"));
//		
//		student1.setName(student.getName());
//		student1.setNumber(student.getNumber());
//		student1.setEmail(student.getEmail());
//		student1.setCgpa(student.getCgpa());
//		
//		  if(student.getDepartment()!=null){
//		        deptrepo.save(student.getDepartment());
//		        student1.setDepartment(student.getDepartment());
//		    }
//
//		    if(student.getCourselist()!=null){
//		        for(Course c : student.getCourselist()){
//		            courserepo.save(c);
//		        }
//		        student1.setCourselist(student.getCourselist());
//		    }
//		    
//		    return sturepo.save(student1);
//		    
//		
//	}
//	
//	
//
//}
