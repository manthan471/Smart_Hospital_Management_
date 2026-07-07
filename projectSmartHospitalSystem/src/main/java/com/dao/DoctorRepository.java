package com.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long>{

	 @Query("SELECT d FROM Doctor d LEFT JOIN FETCH d.departments")
	    List<Doctor> findAllDoctors();
}