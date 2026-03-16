package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Exception.AppointmentNotFoundException;
import com.Exception.DoctorNotFoundException;
import com.Exception.PatientNotFoundException;
import com.dao.AppointmentRepository;
import com.dao.DoctorRepository;
import com.dao.InsuranceRepository;
import com.dao.PatientRepository;
import com.model.Appointment;
import com.model.Doctor;
import com.model.Patient;

import jakarta.persistence.EntityNotFoundException;

@Service
public class AppointmentService {
	
	@Autowired
	private AppointmentRepository appointmentRepository;
	@Autowired
	private DoctorRepository doctorRepository;
	@Autowired
	private PatientRepository patientrepository;
	
	public void createNewAppointment(Appointment appointment,Long doctorId,Long patientId) {
		
	Patient patient=	patientrepository.findById(patientId).orElseThrow(()->new PatientNotFoundException("patient not found"));
	Doctor doctor=	doctorRepository.findById(doctorId).orElseThrow(()->new DoctorNotFoundException("doctor not found"));
		
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		
		
		appointmentRepository.save(appointment);
		
		
		
		
	}
	
	public Appointment getById(Long AppointmentId) {
		
	Appointment appointment=	appointmentRepository.findById(AppointmentId).orElseThrow(()->new AppointmentNotFoundException("Appointment not found"));
		
		return appointment;
	}
	
	public List<Appointment> getAll(){
		return appointmentRepository.findAll();
		
	}
	
	public void delete(Long AppointmentId) {
		Appointment appointment=appointmentRepository.findById(AppointmentId).orElseThrow(()->new AppointmentNotFoundException("Appointment not found"));
		appointmentRepository.delete(appointment);
	}
	
	
	
	public Appointment updateAppointment(Long appointmentId, Appointment updatedAppointment, Long doctorId, Long patientId) {

         Appointment existingAppointment = appointmentRepository.findById(appointmentId)
                                                                                      .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));



existingAppointment.setAppointmenttime(updatedAppointment.getAppointmenttime());
existingAppointment.setReason(updatedAppointment.getReason());


           if (doctorId != null) {
              Doctor doctor = doctorRepository.findById(doctorId)
                 .orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));
                   existingAppointment.setDoctor(doctor);
                }

if (patientId != null) {
Patient patient = patientrepository.findById(patientId)
.orElseThrow(() -> new PatientNotFoundException("Patient not found"));
existingAppointment.setPatient(patient);
}

return appointmentRepository.save(existingAppointment);
}
	

}
