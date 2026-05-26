package com.arunit.ecomm.dto;

import lombok.Data;

@Data
public class CustomerDto {
    // These now match the 'customer' group in your Angular ngOnInit
    private String firstName; 
    private String lastName;
    private String email;
    private Long phoneNo;

    // Helper method to get full name for your Entity
    public String getFullName() {
        return (firstName != null ? firstName : "") + " " + (lastName != null ? lastName : "");
    }
}