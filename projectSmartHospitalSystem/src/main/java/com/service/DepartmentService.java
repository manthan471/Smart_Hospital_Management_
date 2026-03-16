package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Exception.DepartmentNotFoundException;
import com.dao.DepartmentRepository;
import com.model.Department;

@Service
public class DepartmentService {
	
	@Autowired
	private DepartmentRepository departmentrepository;
	
	public void addDepartment(Department department) {
		departmentrepository.save(department);
		
	}
	
	public Department getById(Long deptId) {
		Department department = departmentrepository.findById(deptId).orElseThrow(()->new DepartmentNotFoundException("Department not found"));
		
		
		return department;
		
		
	}
	
	public List<Department> getAll(){
	return departmentrepository.findAll();
		
	}
	
	public void delete(Long deptId) {
		Department department = departmentrepository.findById(deptId).orElseThrow(()-> new  DepartmentNotFoundException("Department not found"));
		
		departmentrepository.delete(department);
		
	}
	
	public Department update(Long deptId, Department updatedDept) {
	    
	    Department department = departmentrepository.findById(deptId)
	            .orElseThrow(() -> new DepartmentNotFoundException("Department not found"));

	    
	    
	        department.setName(updatedDept.getName());
	    

	   
	    return departmentrepository.save(department);
	}
	

}
