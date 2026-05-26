package com.arunit.ecomm.response;

import com.arunit.ecomm.dto.CustomerDto;

import lombok.Data;

@Data
public class AuthResponse {
	private CustomerDto customer;
	private String tockens;

}
