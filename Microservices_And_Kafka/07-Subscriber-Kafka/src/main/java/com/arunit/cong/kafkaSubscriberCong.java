package com.arunit.cong;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;

import com.arunit.binding.Order;
import com.arunit.constants.KafkaConstants;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringDeserializer;

@Configuration
public class kafkaSubscriberCong {
	
	@Bean
	public ConsumerFactory<String, Order> consumerFactory(){
		Map<String, Object> configProps=new HashMap<String, Object>();
		configProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, KafkaConstants.Host);
		configProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
		configProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
		
		return new DefaultKafkaConsumerFactory<>(configProps); 
		
		
	}
	@Bean
	public ConcurrentKafkaListenerContainerFactory<String, Order> kafkaListnerFactory(){
		ConcurrentKafkaListenerContainerFactory<String, Order> factory= new ConcurrentKafkaListenerContainerFactory<String, Order>();
		factory.setConsumerFactory(consumerFactory());
		return factory;
	}

}
