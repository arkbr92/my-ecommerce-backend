package com.arunit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;


@RestController

public class CircuitRestController {
	
	@GetMapping("/data")
	@CircuitBreaker(fallbackMethod="getDataFromDb",name="ashokait")
	public String getData() {
		System.out.println("Redis Method called...");
		int i=10/0;
		return "redis data Sent to your email";
		
	}
	public String getDataFromDb(Throwable t) {
		System.out.println("DB Method is called...");
		return "DB data Sent to your email";
		
	}

}
