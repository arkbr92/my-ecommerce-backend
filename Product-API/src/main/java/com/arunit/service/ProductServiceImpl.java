package com.arunit.service;


import java.util.List;


import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.arunit.dto.ProductCategoryDto;
import com.arunit.dto.ProductDto;


import com.arunit.mapper.ProductCategoryMapper;
import com.arunit.mapper.ProductMapper;
import com.arunit.repo.ProductCategoryRepo;
import com.arunit.repo.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private ProductCategoryRepo categoryRepo;
	
	
	

	@Override
	public List<ProductCategoryDto> findAllCategories() {
		
		
		//Normal method before JAVA 1.7
		
		/*List<ProductCategory> categories = categoryRepo.findAll();
		
		List<ProductCategoryDto> dtosList = new ArrayList<>();
		
		for(ProductCategory category : categories) {
			ProductCategoryDto dto = ProductCategoryMapper.convertToDto(category);
			dtosList.add(dto);
			
		return dtosList;
		}*/
		
		
		//java 8 features
		
		return categoryRepo.findAll()
		            .stream()
		            .map(ProductCategoryMapper :: convertToDTO)
		            .collect(Collectors.toList());
		
	}

	@Override
	public List<ProductDto> findProductByCategoryId(Long id) {
		
		return productRepo.findByCategoryId(id)
				          .stream()
				          .map(ProductMapper :: convertToDTO)
				          .collect(Collectors.toList());
	}

	@Override
	public ProductDto findByProductId(Long productId) {
		/*Optional<Product> findById = productRepo.findById(productId);
		if(findById.isPresent()) {
			Product product = findById.get();
			return ProductMapper.convertToDTO(product);
		}*/
		return productRepo.findById(productId)
				          .map(ProductMapper :: convertToDTO)
				          .orElse(null);
	}

	@Override
	public List<ProductDto> findByProductName(String productName) {
		
		return productRepo.findByNameContaining(productName)
				          .stream()
				          .map(ProductMapper :: convertToDTO)
				          .collect(Collectors.toList());
		
	}

}
