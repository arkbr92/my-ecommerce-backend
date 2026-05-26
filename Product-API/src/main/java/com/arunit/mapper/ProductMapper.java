package com.arunit.mapper;

import org.modelmapper.ModelMapper;

import com.arunit.dto.ProductDto;
import com.arunit.entity.Product;

public class ProductMapper {
	public static final ModelMapper modelMapper = new ModelMapper();
	
	public static ProductDto convertToDTO(Product entity) {
		return modelMapper.map(entity, ProductDto.class);
	}
	
	public static Product convertToEntity(ProductDto productDto) {
		return modelMapper.map(productDto, Product.class);
		
	}

}
