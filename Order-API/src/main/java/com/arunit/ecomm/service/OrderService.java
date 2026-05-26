package com.arunit.ecomm.service;

import java.util.List;

import com.arunit.ecomm.dto.OrderDto;
import com.arunit.ecomm.dto.PaymentCallBackDto;

import com.arunit.ecomm.request.PurchaseOrderRequest;
import com.arunit.ecomm.respose.PurchaseOrdeeResponse;

public interface OrderService {
	
	public PurchaseOrdeeResponse createOrder(PurchaseOrderRequest orderRequest);
	
	
	
	public PurchaseOrdeeResponse updateOrder(PaymentCallBackDto paymentCallBackDto);
	
	public List<OrderDto> getOrderByEmail(String email);
	

}
