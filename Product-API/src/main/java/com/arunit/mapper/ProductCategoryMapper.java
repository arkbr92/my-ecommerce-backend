package com.arunit.mapper;

import org.modelmapper.ModelMapper;

import com.arunit.dto.ProductCategoryDto;
import com.arunit.entity.ProductCategory;

public class ProductCategoryMapper {
	public static  final ModelMapper modelMapper=new ModelMapper();
	
	public static ProductCategoryDto convertToDTO(ProductCategory entity) {
		return modelMapper.map(entity, ProductCategoryDto.class);
		
		
	}
	public static ProductCategory convertToEntity(ProductCategoryDto categoryDto) {
		return modelMapper.map(categoryDto, ProductCategory.class);
	}

}
