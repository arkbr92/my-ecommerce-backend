package com.arunit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.arunit.constant.AppConstants;

@Service
public class OrderService {
	
	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;
	
	public String addMsg(Object object) {
		
		kafkaTemplate.send(AppConstants.TOPIC,object);
		
		return "Msg Published To Kafka Topic";
		
	}
	

}
