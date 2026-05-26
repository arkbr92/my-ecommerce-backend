package com.arunit.ecomm.dto;

import java.sql.Date;




import lombok.Data;

@Data
public class CustomerDto {

	private Integer id;
	private String name;
	private String email;
	private String password;
	private String oldPwd;
	private String newPwd;
	private String confmPwd;
	private String updatedPwd;
	private Long phoneNo;
	private Date dateCreated;
	private Date lastUpdated;

}
