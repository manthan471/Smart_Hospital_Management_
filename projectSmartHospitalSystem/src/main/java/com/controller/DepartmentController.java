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

import com.model.Department;
import com.service.DepartmentService;

@RestController
public class DepartmentController {

	
	 @Autowired
	    private DepartmentService departmentService;

	    @PostMapping("/department/add")
	    public void addDepartment(@RequestBody Department department) {
	        departmentService.addDepartment(department);
	    }

	    @GetMapping("/department/get/{id}")
	      public Department getDepartment(@PathVariable Long id) {
	        return departmentService.getById(id);
	    }

	    @GetMapping("/department/get/all")
	      public List<Department> getAllDepartments() {
	        return departmentService.getAll();
	    }

	    @PutMapping("/department/update/{id}")
	        public Department updateDepartment(@PathVariable Long id, @RequestBody Department department) {
	        return departmentService.update(id, department);
	    }

	    @DeleteMapping("/department/delete/{id}")
	      public void deleteDepartment(@PathVariable Long id) {
	        departmentService.delete(id);
	    }
}
