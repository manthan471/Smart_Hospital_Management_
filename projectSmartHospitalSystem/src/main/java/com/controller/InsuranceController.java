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

import com.model.Insurance;
import com.service.InsuranceService;

@RestController
public class InsuranceController {
	
	@Autowired
	InsuranceService insuranceservice;
	
	 @PostMapping("/insurance/assign/{patientId}")
	    public void assignInsurance(@RequestBody Insurance insurance, @PathVariable Long patientId) {
	        insuranceservice.assignInsuranceToPatient(insurance, patientId);
	    }

	    @GetMapping("/insurance/get/{id}")
	      public Insurance getInsurance(@PathVariable Long id) {
	        return insuranceservice.getById(id);
	    }

	    @GetMapping("/insurance/get/all")
	       public List<Insurance> getAllInsurances() {
	        return insuranceservice.getAll();
	    }

	    @PutMapping("/insurance/update/{id}")
	          public Insurance updateInsurance(@PathVariable Long id, @RequestBody Insurance insurance) {
	        return insuranceservice.update(id, insurance);
	    }

	    @DeleteMapping("/insurance/delete/{id}")
	      public void deleteInsurance(@PathVariable Long id) {
	        insuranceservice.delete(id);

}
}
