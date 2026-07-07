package com.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Exception.DoctorNotFoundException;
import com.dao.DepartmentRepository;
import com.dao.DoctorRepository;
import com.model.Department;
import com.model.Doctor;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DoctorService {
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	@Autowired
	private DepartmentRepository  departmentRepository;
	
	
	
	
	
	 public Doctor addDoctor(Doctor doctor) {

	        List<Department> attachedDepartments = new ArrayList<>();

	        if (doctor.getDepartments() != null) {

	            for (Department dept : doctor.getDepartments()) {

	                Department existingDept = departmentRepository
	                        .findById(dept.getId())
	                        .orElseThrow(() -> 
	                            new RuntimeException("Department not found with id: " + dept.getId()));

	                attachedDepartments.add(existingDept);
	            }
	        }

	        doctor.setDepartments(attachedDepartments);

	        return doctorRepository.save(doctor);
	    }
	 
	 public Doctor getById(Long doctorid) {
		Doctor doctor= doctorRepository.findById(doctorid).orElseThrow(()-> new DoctorNotFoundException("Doctor not found"));
		
		return doctor;
		
		 
		 
	 }
	 
	 public List<Doctor> getAll(){
		return  doctorRepository.findAll();
		
	 }
	 
	 public void deleteDoctor(Long doctorId) {
		 Doctor doctor=doctorRepository.findById(doctorId).orElseThrow(()-> new DoctorNotFoundException("Doctor not found"));
		 
		 doctorRepository.delete(doctor);
		 
	 }
	 
	    
	    public Doctor updateDoctor(Doctor doctor, Long id) {

	        Doctor doctor1 = doctorRepository.findById(id)
	                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));

	        doctor1.setName(doctor.getName());
	        doctor1.setSpecialization(doctor.getSpecialization());
	        doctor1.setEmail(doctor.getEmail());

	        
	        if (doctor.getDepartments() != null) {
	            doctor1.getDepartments().clear();

	            doctor.getDepartments().forEach(dept -> {

	                Department department = departmentRepository
	                        .findById(dept.getId())
	                        .orElseThrow(() -> new EntityNotFoundException("Department not found"));

	                doctor1.getDepartments().add(department);
	            });
	        }

	        return doctorRepository.save(doctor1);
	    }

}
