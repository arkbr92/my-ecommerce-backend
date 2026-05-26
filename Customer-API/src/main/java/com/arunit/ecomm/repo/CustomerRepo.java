package com.arunit.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arunit.ecomm.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {
	
	public Customer findByEmail(String email);

}
