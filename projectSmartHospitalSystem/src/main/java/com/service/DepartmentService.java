package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.DepartmentRepository;
import com.model.Department;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // CREATE
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // GET BY ID
    public Department getById(Long deptId) {
        return departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    // GET ALL
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    // DELETE
    public void delete(Long deptId) {
        Department department = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        departmentRepository.delete(department);
    }

    // UPDATE
    public Department update(Long deptId, Department updatedDept) {

        Department department = departmentRepository.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        department.setName(updatedDept.getName());

        return departmentRepository.save(department);
    }
}