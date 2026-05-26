package com.arunit.ecomm.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class OrderDto {
	private String orderId;
	private String orderTrackingNum;
	private String razorPayOrderId;
	
	private String email;
	private String orderStatus;
	private Double totalPrice;
	private String totalQuantity;
	

	private String razorPayPaymentId;
	private String invoiceUrl;
	
	private LocalDate delivaryDate;
	private LocalDate dateCreated;
	private LocalDate lastUpdated;

}
