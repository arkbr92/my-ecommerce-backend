package com.arunit.ecomm.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arunit.ecomm.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {

}
