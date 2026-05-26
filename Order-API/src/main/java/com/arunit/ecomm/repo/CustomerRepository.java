package com.arunit.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arunit.ecomm.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
	public Customer findByEmail(String email);

}
