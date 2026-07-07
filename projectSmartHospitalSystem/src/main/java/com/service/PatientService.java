package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.Exception.PatientNotFoundException;
import com.dao.PatientRepository;
import com.model.Insurance;
import com.model.Patient;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class PatientService {
	
	@Autowired
	private PatientRepository PatientRepository;
	
	public void addPatient(Patient patient) {
		PatientRepository.save(patient);
		
	}
	@Cacheable(value = "patients", key = "#patientid")
	@Transactional
	public Patient getById(Long patientid) {
		Patient patient=PatientRepository.findById(patientid).orElseThrow(()->new PatientNotFoundException("Patient not found"));
		patient.getAppointments().size(); //force
		return patient;
		
		
	}
	
	@Cacheable(value = "patientsList")
	public List<Patient> getAll(){
	return 	PatientRepository.findAll();
		
	}
	
	
	
	@CacheEvict(value = "patients", key = "#patientid")
	public void deletePatient(Long patientid) {
	Patient patient=	PatientRepository.findById(patientid).orElseThrow(()-> new PatientNotFoundException("Patient not found"));
	PatientRepository.delete(patient);
	}
	
	@CachePut(value = "patients", key = "#id")
	@Transactional
	public Patient updatePatient(Patient patient, Long id) {

	    Patient patient1 = PatientRepository.findById(id)
	        .orElseThrow(() -> new PatientNotFoundException("Patient not found"));

	    patient1.setName(patient.getName());
	    patient1.setBirthDate(patient.getBirthDate());
	    patient1.setEmail(patient.getEmail());
	    patient1.setGender(patient.getGender());
	    patient1.setBloodgroup(patient.getBloodgroup());

	    if (patient.getInsurance() != null) {

	        if (patient1.getInsurance() == null) {
	            Insurance newInsurance = new Insurance();
	            newInsurance.setPatient(patient1);
	            patient1.setInsurance(newInsurance);
	        }

	        Insurance existingInsurance = patient1.getInsurance();
	        existingInsurance.setProvider(patient.getInsurance().getProvider());
	        existingInsurance.setPolicyNumber(patient.getInsurance().getPolicyNumber());
	    }

	    return PatientRepository.save(patient1);
	}
	

}