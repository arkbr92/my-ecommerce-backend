package com.arunit.ecomm.service;



import java.time.LocalDate;

import java.util.Arrays;
import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.arunit.ecomm.dto.WatiParameter;
import com.arunit.ecomm.dto.WatiRequest;
import com.arunit.ecomm.dto.WatiResponse;
import com.arunit.ecomm.entity.Customer;
import com.arunit.ecomm.entity.Order;
import com.arunit.ecomm.repo.OrderRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NotificationServiceImpl implements NotificationService {
	
	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private EmailService emailServicel;
	/*
	@Autowired
	private RestTemplate restTemplate;
	
	
	@Value("${wati.tocken}")
	private String watiTocken;
	@Value("${wati.template.name}")
	private String templateName;
	@Value("${wati.endPoint.url}")
	private String watiEndPointUrl;*/
	
	
	
	

	@Override
	public Integer sendDeliveryNotification() {
		List<Order> orders = orderRepo.findByDeliveryDate(LocalDate.now());
		for(Order order : orders) {
			Customer customer = order.getCustomer();
			sendEmailNotification(customer.getEmail(), order.getOrderTrackingNum());
			//sendWatiNotification(customer, order.getOrderTrackingNum());
		}
		return orders.size();
		
	}

	@Override
	public Integer sendNotificationToPendingOrders() {
		// TODO Auto-generated method stub
		return null;
	}
	
	private boolean sendEmailNotification(String to, String orderTrackingNum) {
		String subject="Your Order is Out for Delivery";
		String body="Your Order" +orderTrackingNum+ "will be Delivered by 11PM today";
		return emailServicel.sendEmail(to, subject, body);
		
		
		
	}

/*private WatiResponse sendWatiNotification(Customer customer, String orderTrackingNum) {
	
	
	

	String apiUrl= watiEndPointUrl + "?whatsAppNumber=" +customer.getPhoneNo();
	
	WatiParameter nameParam =new WatiParameter();
	nameParam.setName("name");
	nameParam.setValue(customer.getName());
	
	
	WatiParameter trackingParam =new WatiParameter();
	trackingParam.setName("order_tracking_number");
	trackingParam.setValue(orderTrackingNum);
	
	WatiRequest request = new WatiRequest();
	request.setTemplate_name(templateName);
	request.setBroadcast_name(templateName+ "BD");
	request.setParameters(Arrays.asList(nameParam, trackingParam));
	
	
	org.springframework.http.HttpHeaders headers=new org.springframework.http.HttpHeaders();
	headers.setContentType(MediaType.APPLICATION_JSON);
    headers.setBearerAuth(watiTocken);
	
	
	HttpEntity<WatiRequest> entity =new HttpEntity<WatiRequest>(request, headers);
	ResponseEntity<WatiResponse> postForEntity = restTemplate.postForEntity(apiUrl, entity, WatiResponse.class);
	return postForEntity.getBody();
	}*/
}
