package com.model;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Appointment {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	private LocalDateTime appointmenttime;
	
	@Column(length=500)
	private String reason;
	
	@ManyToOne
	@JoinColumn(name="patient_id",nullable=false)
	@JsonIgnore
	private Patient patient;
	
	@ManyToOne
	@JoinColumn(name="doctor_id",nullable=false)
	@JsonIgnore
	private Doctor doctor;

	public Appointment() {
		super();
	}

	public Appointment(long id, LocalDateTime appointmenttime, String reason, Patient patient, Doctor doctor) {
		super();
		this.id = id;
		this.appointmenttime = appointmenttime;
		this.reason = reason;
		this.patient = patient;
		this.doctor = doctor;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public LocalDateTime getAppointmenttime() {
		return appointmenttime;
	}

	public void setAppointmenttime(LocalDateTime appointmenttime) {
		this.appointmenttime = appointmenttime;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	
	
	


}
