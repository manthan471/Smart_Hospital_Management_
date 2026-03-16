package com.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Patient {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String name;

	   
	    private LocalDate birthDate;

	    @Column(unique = true, nullable = false)
	    private String email;

	    private String gender;
	    
	    @Enumerated(EnumType.STRING)
	    private BloodGroup bloodgroup;
	    
	    
	    @OneToOne(cascade=CascadeType.ALL)
	    @JoinColumn(name="insurance_id")
	   
	    private Insurance insurance;
	    
	    @OneToMany(mappedBy="patient",cascade=CascadeType.ALL)
	     @JsonIgnore
	    private List<Appointment> appointments=new ArrayList<>();
	    

		public Patient() {
			super();
		}

		public Patient(Long id, String name, LocalDate birthDate, String email, String gender, BloodGroup bloodgroup,
				Insurance insurance, List<Appointment> appointments) {
			super();
			this.id = id;
			this.name = name;
			this.birthDate = birthDate;
			this.email = email;
			this.gender = gender;
			this.bloodgroup = bloodgroup;
			this.insurance = insurance;
			this.appointments = appointments;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public LocalDate getBirthDate() {
			return birthDate;
		}

		public void setBirthDate(LocalDate birthDate) {
			this.birthDate = birthDate;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getGender() {
			return gender;
		}

		public void setGender(String gender) {
			this.gender = gender;
		}

		public BloodGroup getBloodgroup() {
			return bloodgroup;
		}

		public void setBloodgroup(BloodGroup bloodgroup) {
			this.bloodgroup = bloodgroup;
		}

		public Insurance getInsurance() {
			return insurance;
		}

		public void setInsurance(Insurance insurance) {
			this.insurance = insurance;
		}

		public List<Appointment> getAppointments() {
			return appointments;
		}

		public void setAppointments(List<Appointment> appointments) {
			this.appointments = appointments;
		}
	    

	    

}
