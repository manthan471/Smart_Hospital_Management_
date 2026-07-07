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

import com.model.Doctor;
import com.service.DoctorService;

import jakarta.transaction.Transactional;

@RestController
public class DoctorController {
	
	
	    @Autowired
	    private DoctorService doctorService;

	    @PostMapping(value = "/doctor/add", consumes = "application/json", produces = "application/json")
	    public Doctor addDoctor(@RequestBody Doctor doctor) {
	        return doctorService.addDoctor(doctor);
	    }

	    @GetMapping("/doctor/get/{id}")
	      public Doctor getDoctor(@PathVariable Long id) {
	        return doctorService.getById(id);
	    }

	    @GetMapping("/doctor/get/all")
	      public List<Doctor> getAllDoctors() {
	         return doctorService.getAll();
	    }

	    @PutMapping("/doctor/update/{id}")
	    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
	        return doctorService.updateDoctor(doctor, id);
	    }

	    @DeleteMapping("/doctor/delete/{id}")
	      public void deleteDoctor(@PathVariable Long id) {
	        doctorService.deleteDoctor(id);
	    }

}