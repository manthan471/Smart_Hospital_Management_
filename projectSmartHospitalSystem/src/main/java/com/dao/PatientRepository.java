package com.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.model.Patient;


public interface PatientRepository extends JpaRepository<Patient,Long>{
	
	
}
