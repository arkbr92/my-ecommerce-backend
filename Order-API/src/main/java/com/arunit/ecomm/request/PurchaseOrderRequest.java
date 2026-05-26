package com.arunit.ecomm.request;



import java.util.List;

import com.arunit.ecomm.dto.AddressDto;
import com.arunit.ecomm.dto.CustomerDto;
import com.arunit.ecomm.dto.OrderDto;
import com.arunit.ecomm.dto.OrderItemDto;

import lombok.Data;

@Data
public class PurchaseOrderRequest {
	
	private CustomerDto customer;
	
	private AddressDto address;
	
	private OrderDto order;
	
	private List<OrderItemDto> orderItems;
	

}
