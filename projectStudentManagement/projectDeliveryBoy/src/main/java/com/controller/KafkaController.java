package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.service.KafkaService;

@RestController
public class KafkaController {
	
	@Autowired
	private KafkaService service;
	
	@PostMapping("/update/location")
	public void updateLocation(@RequestBody String location) {
		
		for(int i=0; i<200000; i++) {
		service.addLocation(location+i);
		}
	}
	

}
