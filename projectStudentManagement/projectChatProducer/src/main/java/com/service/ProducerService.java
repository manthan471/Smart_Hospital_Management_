package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.model.Producer;

@Service
public class ProducerService {
	
	
	@Autowired
	private KafkaTemplate<String, Producer> kafka;
	
	public void sendMessage(Producer data) {
		kafka.send("Chat-Topic",data);
	}
	

}
