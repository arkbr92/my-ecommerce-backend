package com.arunit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import com.arunit.binding.Order;
import com.arunit.constants.KafkaConstants;

@SpringBootApplication
public class Application {

	
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		
	}
	@KafkaListener(topics = KafkaConstants.ORDER_TOPIC, groupId="group_ashpkait_order", containerFactory = "kafkaListenerContainerFactory")
	public void subscribeMsg(Order order) {
		System.out.println("***Msg Recieved From Kafka*** ::");
		System.out.println(order);
	}
}
