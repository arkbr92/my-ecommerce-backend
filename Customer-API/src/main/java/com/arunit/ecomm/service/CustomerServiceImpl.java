package com.arunit.ecomm.service;



import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.stereotype.Service;

import com.arunit.ecomm.dto.CustomerDto;
import com.arunit.ecomm.entity.Customer;
import com.arunit.ecomm.mapper.CustomerMapper;
import com.arunit.ecomm.repo.CustomerRepo;
import com.arunit.ecomm.response.AuthResponse;
import com.arunit.ecomm.utils.JwtUtils;

import lombok.SneakyThrows;


@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	private CustomerRepo customerRepo;
	@Autowired
	private BCryptPasswordEncoder encoder;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
    private JwtUtils jwtUtils;
	
	@Autowired
	private AuthenticationManager authManager;
	
	Random rnd = new Random();

	

	@Override
	public Boolean isEmailUnique(String email) {
		Customer c = customerRepo.findByEmail(email);
		return c==null;
	}

	@SneakyThrows
	@Override
	public Boolean register(CustomerDto customerDto) {
		String orgPwd = getRandomPwd();
		String encodedPwd = encoder.encode(orgPwd);
		Customer entity = CustomerMapper.converToEntity(customerDto);
		entity.setPassword(encodedPwd);
		entity.setUpdatedPwd("No");
		Customer savedEntity = customerRepo.save(entity);
		if(savedEntity.getId() !=null) {
			String subject="Registration Success";
			String body="Your login Password ::"+ orgPwd;
				
			return emailService.sendEmail(customerDto.getEmail(),subject,body);
				
			}
		return false;
	}
	@Override
	public Boolean resetPwd(CustomerDto resetPwd) {
		Customer c = customerRepo.findByEmail(resetPwd.getEmail());
		if(c!=null) {
			String newPwd = resetPwd.getNewPwd();
			String encodedPwd = encoder.encode(newPwd);
			c.setPassword(encodedPwd);
			c.setUpdatedPwd("Yes");
			customerRepo.save(c);
			return true;
		}
		return false;
	}
	@Override
	public Boolean forgotPwd(String email) {
		Customer c = customerRepo.findByEmail(email);
		if(c!=null) {
			String subject = "Reset Password Request";
			String body = "Click here to Reset Password";
			emailService.sendEmail(email, subject, body);
			return true;
		}
		return false;
	}
	@Override
	public CustomerDto getCustomerByEmail(String email) {
		Customer findByEmail = customerRepo.findByEmail(email);
		if(findByEmail!=null) {
			return CustomerMapper.converToDto(findByEmail);
		}
		return null;
	}
	@Override
	public AuthResponse login(CustomerDto customerDto) {
	AuthResponse response= null;
	UsernamePasswordAuthenticationToken authTocken=
			new UsernamePasswordAuthenticationToken(customerDto.getEmail(),customerDto.getPassword());
	Authentication authenticate = authManager.authenticate(authTocken);
	if(authenticate.isAuthenticated()) {
		response= new AuthResponse();
		
		Customer findByEmail = customerRepo.findByEmail(customerDto.getEmail());
	    response.setCustomer(CustomerMapper.converToDto(findByEmail));
	    String token = jwtUtils.generateToken(customerDto.getEmail());
	    response.setTockens(token);
	}	
		return response;
	}
	
	private String getRandomPwd() {
		String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
		StringBuilder pwd = new StringBuilder();
		Random rnd = new Random();
		while (pwd.length() < 5) { // length of the random string.
			int index = (int) (rnd.nextFloat() * SALTCHARS.length());
			pwd.append(SALTCHARS.charAt(index));
		}
		return pwd.toString();
	}

}
