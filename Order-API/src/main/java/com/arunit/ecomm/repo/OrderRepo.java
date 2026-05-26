package com.arunit.ecomm.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arunit.ecomm.entity.Order;

public interface OrderRepo extends JpaRepository<Order, Long> {
	public Order findByRazorPayOrderId(String razorPayOrderId);
	
	public List<Order> findByEmail(String email);

}
