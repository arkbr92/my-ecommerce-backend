package com.arunit.ecomm.mapper;

import org.modelmapper.ModelMapper;

import com.arunit.ecomm.dto.CustomerDto;
import com.arunit.ecomm.entity.Customer;

public class CustomerMapper {
	
	public static final ModelMapper modelMapper= new ModelMapper();
	
	public static CustomerDto converToDto(Customer entity) {
		return modelMapper.map(entity, CustomerDto.class);
	}
	
	public static Customer converToEntity(CustomerDto customerDto) {
		return modelMapper.map(customerDto, Customer.class);
	}
	

}
