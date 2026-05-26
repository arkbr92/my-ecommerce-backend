package com.arunit.ecomm.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.arunit.ecomm.dto.CustomerDto;
import com.arunit.ecomm.response.ApiResponse;
import com.arunit.ecomm.response.AuthResponse;
import com.arunit.ecomm.service.CustomerService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerRestController {
	@Autowired
	private CustomerService customerService;
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@RequestBody CustomerDto customerDto){
		ApiResponse<String> response = new ApiResponse<>();
		
		//This Method to check Whether Given Email Already Registered or Not?
		Boolean emailUnique = customerService.isEmailUnique(customerDto.getEmail());
		if(!emailUnique) {
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("Duplicate Mail");
			return ResponseEntity
					             .badRequest()
					             .body(response);
			}
		Boolean registered = customerService.register(customerDto);
		
		//Here ternary Operator Used
		
		response.setStatus(registered ? 201:400);
		response.setMessage(registered ? "Registration Success" : "Registration Failed");
		response.setData(registered ? "User Registered Successfully" : null);

		return ResponseEntity
				             .status(registered ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST)
				             .body(response);
		
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody CustomerDto customerDto){
		ApiResponse<AuthResponse> response = new ApiResponse<AuthResponse>();
		AuthResponse authresponse = customerService.login(customerDto);
		if(authresponse!=null) {
			response.setStatus(200);
			response.setMessage("Login Success");
			response.setData(authresponse);
			return ResponseEntity
			              .ok(response);
		}else {
			response.setStatus(401);
			response.setMessage("Login Failed");
			response.setData(authresponse);
			
			return ResponseEntity
					             .status(HttpStatus.UNAUTHORIZED.value())
					             .body(response);
			
		}
	}
	
	
	@PostMapping("/reset")
	public ResponseEntity<ApiResponse<String>> resetPwd(@RequestBody CustomerDto customerDto){
		ApiResponse<String> response = new ApiResponse<String>();
		CustomerDto customer= customerService.getCustomerByEmail(customerDto.getEmail());
		
		/* passwordEncoder.matches(customerDto.getPassword(), customer.getPassword())  || throw
        new InvalidPasswordException("Old Password is incorrect");*/
		
		if(!passwordEncoder.matches(customerDto.getOldPwd(),customer.getPassword())) {
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("Old Password is incorrect");
			return ResponseEntity
					             .status(HttpStatus.BAD_REQUEST)
					             .body(response);
		}
		Boolean status = customerService.resetPwd(customerDto);
		
		response.setStatus(status ? 200 : 400);
		response.setMessage(status ? "Success" : "failed");
		response.setData(status ? "Password Reset Successfully" : "Password Reset failed " );
		return ResponseEntity
				             .status(status ? HttpStatus.OK : HttpStatus.BAD_REQUEST)
				             .body(response);
	}
	
	
	
	@GetMapping("/forgot-pwd/{email}")
	public ResponseEntity<ApiResponse<String>> forgtPwd(@PathVariable("email") String email){
		ApiResponse<String> response = new ApiResponse<String>();
		Boolean status = customerService.forgotPwd(email);
		
			response.setStatus(status? 200 :404);
			response.setMessage(status ? "Success" : "failed");
			response.setData(status ? "Password Reset Successfully" : "No Account found ");
			return ResponseEntity
					            .status(status ? HttpStatus.OK : HttpStatus.NOT_FOUND)
					            .body(response);
			
	}
	
	
	

}
