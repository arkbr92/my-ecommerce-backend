package com.arunit.dto;

import java.math.BigDecimal;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ProductDto {
	
	private Long id;
	private String name;
	private String description;
	private String title;
	private BigDecimal unitPrice;
	private String imageUrl;
	private Boolean active;
	private Integer unitsInStock;
	private Date dateCreated;
	private Date lastUpdated;

}
