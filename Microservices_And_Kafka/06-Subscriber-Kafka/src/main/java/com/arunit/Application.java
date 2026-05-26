package com.arunit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import com.arunit.constant.AppConstant;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@KafkaListener(topics = AppConstant.TOPIC, groupId="group_Arunbrit_order")
	public void subscribeMsg(String object) {
		System.out.println("***Msg Recieved From Kafka*** :: ");
		System.out.println(object);
	}
}
