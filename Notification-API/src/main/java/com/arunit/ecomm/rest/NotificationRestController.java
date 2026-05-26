package com.arunit.ecomm.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arunit.ecomm.response.ApiResponse;
import com.arunit.ecomm.service.NotificationService;



@RestController
public class NotificationRestController {
	
	@Autowired
	private NotificationService impl;
	
	@GetMapping("/demo")
	public String demo() {
		impl.sendDeliveryNotification();
		return "Success";
		
	}
	/*@GetMapping("/delivery")
	public ResponseEntity<ApiResponse<Integer>> sendDeliveryNotification(){
		   ApiResponse<Integer> response = new ApiResponse<>();
		   Integer sendDeliveryNotification = impl.sendDeliveryNotification();
		   response.setStatus(200);
		   response.setMessage("Delivery notifications sent successfully");
		   response.setData(sendDeliveryNotification);
		   return new ResponseEntity<ApiResponse<Integer>>(response,HttpStatus.OK);
		
	}
	*/
	

}
