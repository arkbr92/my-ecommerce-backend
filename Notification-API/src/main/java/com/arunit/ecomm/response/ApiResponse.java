package com.arunit.ecomm.response;

import java.util.List;

import com.arunit.ecomm.dto.OrderDto;

import lombok.Data;

@Data
public class ApiResponse<T> {
	private Integer status;
	private String message;
	private T data;

}
