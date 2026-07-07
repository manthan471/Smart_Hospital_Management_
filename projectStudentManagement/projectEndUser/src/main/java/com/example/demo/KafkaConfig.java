package com.example.demo;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConfig {

  
	
	@KafkaListener(topics="location-topic",groupId="delivery-boy-group")
	public void getLocation(String val) {
		System.out.println("Received location: " + val);
		
	}

}
