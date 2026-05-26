package com.arunit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arunit.entity.ProductCategory;

public interface ProductCategoryRepo extends JpaRepository<ProductCategory, Long> {

}
