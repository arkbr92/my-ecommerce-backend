package com.arunit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arunit.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long>{
	
	//select * from products where category_id = :categoryId
	public List<Product> findByCategoryId(Long categoryId);
	// select * from Products where name like '%name%'
	
	public List<Product> findByNameContaining(String productName);
	//public List<Product> findByNameLike(String productName);

}
