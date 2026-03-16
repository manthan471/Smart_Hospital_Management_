package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.model.Appointment;
import com.service.AppointmentService;

@RestController
public class AppointmentController {
	
	 @Autowired
	    private AppointmentService appointmentService;

	 @PostMapping("/appointment/add")
	 public void createAppointment(@RequestBody Appointment appointment) {

	     Long patientId = appointment.getPatient().getId();
	     Long doctorId = appointment.getDoctor().getId();

	     appointmentService.createNewAppointment(appointment, doctorId, patientId);
	 }
	 
	    @GetMapping("/appointment/get/{id}")
	        public Appointment getAppointment(@PathVariable Long id) {
	         return appointmentService.getById(id);
	    }

	    @GetMapping("/appointment/get/all")
	      public List<Appointment> getAllAppointments() {
	        return appointmentService.getAll();
	    }

	    @PutMapping("/appointment/update/{id}")
	       public Appointment updateAppointment(@PathVariable Long id,
	                                          @RequestBody Appointment appointment,
	                                          @RequestParam Long doctorId,
	                                          @RequestParam Long patientId) {
	        return appointmentService.updateAppointment(id, appointment, doctorId, patientId);
	    }

	    @DeleteMapping("/appointment/delete/{id}")
	    public void deleteAppointment(@PathVariable Long id) {
	        appointmentService.delete(id);
	    }

}
