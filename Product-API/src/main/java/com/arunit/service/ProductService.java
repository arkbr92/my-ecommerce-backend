package com.arunit.service;

import java.util.List;

import com.arunit.dto.ProductCategoryDto;
import com.arunit.dto.ProductDto;



public interface ProductService {
	public List<ProductCategoryDto> findAllCategories();
	
	public List<ProductDto> findProductByCategoryId(Long id);
	
	public ProductDto findByProductId(Long productId);
	
	public List<ProductDto> findByProductName(String productName);

}
