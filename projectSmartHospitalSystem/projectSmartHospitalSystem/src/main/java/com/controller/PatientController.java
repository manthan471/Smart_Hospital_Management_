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

import com.model.Patient;
import com.service.PatientService;

@RestController
public class PatientController {
	
	@Autowired
	private PatientService patientservice;
	
	@PostMapping("/patient/add")
	public void addPatient(@RequestBody Patient patient) {
		
		patientservice.addPatient(patient);
		
		
	}
	
	 @GetMapping("/patient/get/{id}")
	    public Patient getPatient(@PathVariable Long id) {
	        return patientservice.getById(id);
	    }

	 @GetMapping("/patient/get/all")
	    public List<Patient> getAllPatients() {
	        return patientservice.getAll();
	    }

	 @PutMapping(value = "/patient/update/{id}", 
	            consumes = "application/json",
	            produces = "application/json")
	public Patient updatePatient(@PathVariable Long id,
	                                     @RequestBody Patient patient) {
		 
	    return patientservice.updatePatient(patient, id);
	}

	       @DeleteMapping("/patient/delete/{id}")
	    public void deletePatient(@PathVariable Long id) {
	        patientservice.deletePatient(id);
	    }
	

}
