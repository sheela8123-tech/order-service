package com.orderservice.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

	@Autowired
	KafkaTemplate<String, String> kafkaTemplate;
	
	public void producerMessage(String _topic, String _message)
	{
		kafkaTemplate.send(_topic, _message);
	}
}
