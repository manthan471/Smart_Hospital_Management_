package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Exception.InsuranceNotFoundException;
import com.Exception.PatientNotFoundException;
import com.dao.InsuranceRepository;
import com.dao.PatientRepository;
import com.model.Insurance;
import com.model.Patient;

import jakarta.persistence.EntityNotFoundException;

@Service
public class InsuranceService {
	
	@Autowired
	private InsuranceRepository insuranceRepository;
	@Autowired
	private PatientRepository patientrepository;
	
	 
	
	public void assignInsuranceToPatient(Insurance insurance,Long patientid) {
		Patient patient=patientrepository.findById(patientid).orElseThrow(()-> new PatientNotFoundException("patient not found"));
		
	
		patient.setInsurance(insurance);
		
		patientrepository.save(patient);
		
	}
	
	public Insurance getById(Long insuranceId) {
		Insurance insurance = insuranceRepository.findById(insuranceId).orElseThrow(()-> new InsuranceNotFoundException("insurance not found"));
		return insurance;
		
		
	}
	
	public List<Insurance> getAll(){
		return insuranceRepository.findAll();
		
	}
	
	public void delete(Long insuranceId) {
		Insurance insurance =insuranceRepository.findById(insuranceId).orElseThrow(()-> new InsuranceNotFoundException("insurance not found"));
		insuranceRepository.delete(insurance);
		
	}
	
	public Insurance update(Long insuranceId, Insurance updatedInsurance) {

	    Insurance existingInsurance = insuranceRepository.findById(insuranceId)
	            .orElseThrow(() -> 
	                new InsuranceNotFoundException("Insurance not found"));

	    existingInsurance.setPolicyNumber(updatedInsurance.getPolicyNumber());
	    existingInsurance.setValidUntil(updatedInsurance.getValidUntil());
	    existingInsurance.setProvider(updatedInsurance.getProvider());

	    return insuranceRepository.save(existingInsurance);
	}
	

}
