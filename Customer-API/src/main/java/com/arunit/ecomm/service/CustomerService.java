package com.arunit.ecomm.service;

import com.arunit.ecomm.dto.CustomerDto;
import com.arunit.ecomm.response.AuthResponse;

public interface CustomerService {
	
	public Boolean isEmailUnique(String email);
	public Boolean register(CustomerDto customerDto);
	public CustomerDto getCustomerByEmail(String email);
	public Boolean resetPwd(CustomerDto resetPwd);
	public AuthResponse login(CustomerDto customerDto);
	public Boolean forgotPwd(String email);
	
	

}
