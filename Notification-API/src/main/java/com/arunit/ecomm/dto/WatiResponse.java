package com.arunit.ecomm.dto;

import java.util.List;

import lombok.Data;

@Data
public class WatiResponse {
	private String result;
	private Long phone_numbers;
	private List<WatiParameter> parameters;
	private boolean validWhatsAppNumber;
	private String name;
	private String oderedNumber;

}
