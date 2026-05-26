package com.arunit.ecomm.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.arunit.ecomm.dto.OrderDto;
import com.arunit.ecomm.dto.PaymentCallBackDto;
import com.arunit.ecomm.request.PurchaseOrderRequest;
import com.arunit.ecomm.response.ApiResponse;
import com.arunit.ecomm.respose.PurchaseOrdeeResponse;
import com.arunit.ecomm.service.OrderService;

@CrossOrigin("http://localhost:4200")
@RestController
public class OrderRestController {
	
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/order")
	public ResponseEntity<ApiResponse<PurchaseOrdeeResponse>> createOrder(@RequestBody PurchaseOrderRequest request){
		ApiResponse<PurchaseOrdeeResponse> response = new ApiResponse<>();
		PurchaseOrdeeResponse orderRespons = orderService.createOrder(request);
		if(orderRespons !=null) {
			response.setStatus(200);
			response.setMessage("Order Created");
			response.setData(orderRespons);
			return new ResponseEntity<ApiResponse<PurchaseOrdeeResponse>>(response,HttpStatus.CREATED);
			
		}else {
			response.setStatus(500);
			response.setMessage("Order failed");
			response.setData(null);
			return new ResponseEntity<ApiResponse<PurchaseOrdeeResponse>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}
	@PutMapping("/order")
	public ResponseEntity<ApiResponse<PurchaseOrdeeResponse>> updateOrder(@RequestBody PaymentCallBackDto request){
		ApiResponse<PurchaseOrdeeResponse> response = new ApiResponse<>();
		PurchaseOrdeeResponse orderRespons = orderService.updateOrder(request);
		if(orderRespons !=null) {
			response.setStatus(200);
			response.setMessage("Order Updated");
			response.setData(orderRespons);
			return new ResponseEntity<>(response,HttpStatus.OK);
			
		}else {
			response.setStatus(500);
			response.setMessage("Order Updation failed");
			response.setData(null);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}
	@GetMapping("/orders/{email}")
	public ResponseEntity<ApiResponse<List<OrderDto>>> getOrderByEmail(@PathVariable("email") String email){
		ApiResponse<List<OrderDto>> response = new ApiResponse<>();
		 List<OrderDto> orderByEmail = orderService.getOrderByEmail(email);
		if(!orderByEmail.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Order Fetched");
			response.setData(orderByEmail);
			return new ResponseEntity<>(response,HttpStatus.OK);
			
		}else {
			response.setStatus(404);
			response.setMessage("Order Failed to Fetch");
			response.setData(null);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}
}
