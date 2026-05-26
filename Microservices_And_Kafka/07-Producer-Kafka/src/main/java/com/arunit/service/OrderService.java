package com.arunit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.arunit.binding.Order;
import com.arunit.constants.AppConstants;

@Service
public class OrderService {
	
	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;
	
	public String addMsg(Order order) {
		kafkaTemplate.send(AppConstants.Topic, order);
		return "Msg Published To Kafka Topic";
		}

}
