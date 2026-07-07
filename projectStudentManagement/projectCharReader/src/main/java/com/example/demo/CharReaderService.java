package com.example.demo;

import com.model.Producer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CharReaderService {
	
	@KafkaListener(topics="Chat-Topic",groupId="Chat-group")
	public void readMessage(Producer val) {
		System.out.println(val);
	}

}
