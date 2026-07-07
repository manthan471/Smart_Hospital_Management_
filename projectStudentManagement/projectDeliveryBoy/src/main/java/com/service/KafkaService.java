package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {
	
	  @Autowired
	  private KafkaTemplate<String, String> kafka;
	
	public void addLocation(String location) {
		
		
		
		kafka.send("location-topic",location);
		
	}
	

}
