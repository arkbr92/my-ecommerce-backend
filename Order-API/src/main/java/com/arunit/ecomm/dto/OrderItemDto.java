package com.arunit.ecomm.dto;

import lombok.Data;

@Data
public class OrderItemDto {
	private Long id;
	private int quantity;
	private Double unitPrice;
	private String imageUrl;
	private String productName;

}
