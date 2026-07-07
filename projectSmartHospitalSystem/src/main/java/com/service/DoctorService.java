package com.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.dao.DepartmentRepository;
import com.dao.DoctorRepository;
import com.model.Department;
import com.model.Doctor;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // ✅ CREATE DOCTOR (FIXED MANY TO MANY)
    public Doctor addDoctor(Doctor doctor) {

        List<Department> managedDepartments = new ArrayList<>();

        for (Department dept : doctor.getDepartments()) {

            Department existingDept = departmentRepository.findById(dept.getId())
                    .orElseThrow(() -> new RuntimeException("Department not found: " + dept.getId()));

            managedDepartments.add(existingDept);
        }

        doctor.setDepartments(managedDepartments);

        return doctorRepository.save(doctor);
    }

    // ✅ GET BY ID
    public Doctor getById(Long doctorid) {
        return doctorRepository.findById(doctorid)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
    }

    // ✅ GET ALL
    
    public List<Doctor> getAll() {
        return doctorRepository.findAllDoctors();
    }

    // ✅ DELETE
    public void deleteDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        doctorRepository.delete(doctor);
    }

    // ✅ UPDATE
    public Doctor updateDoctor(Doctor doctor, Long id) {

        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        existingDoctor.setName(doctor.getName());
        existingDoctor.setSpecialization(doctor.getSpecialization());
        existingDoctor.setEmail(doctor.getEmail());

        if (doctor.getDepartments() != null) {

            List<Department> updatedDepartments = new ArrayList<>();

            for (Department dept : doctor.getDepartments()) {

                Department existingDept = departmentRepository.findById(dept.getId())
                        .orElseThrow(() -> new RuntimeException("Department not found: " + dept.getId()));

                updatedDepartments.add(existingDept);
            }

            existingDoctor.getDepartments().clear();
            existingDoctor.getDepartments().addAll(updatedDepartments);
        }

        return doctorRepository.save(existingDoctor);
    }
}