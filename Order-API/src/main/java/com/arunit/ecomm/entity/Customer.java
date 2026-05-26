package com.arunit.ecomm.entity;

import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer")
@Setter
@Getter
public class Customer {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name ="name")
	private String name;
	
	@Column(name ="email")
	private String email;
	
	@Column(name ="oldPwd")
	private String oldPwd;
	
	@Column(name ="confmPwd")
	private String confmPwd;
	
	@Column(name ="newPwd")
	private String newPwd;
	
	@Column(name ="updatedPwd")
	private String updatedPwd;
	
	@Column(name ="pwd")
	private String password;
	
	@Column(name ="phNo")
	private Long phoneNo;
	
	@Column(name = "date_Created")
	@CreationTimestamp
	private Date dateCreated;
	
	@Column(name ="last_updated")
	@UpdateTimestamp
	private Date lastUpdated;
	
	@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private Set<Order> orders = new HashSet<>();

    // Helper method to link the two sides
    public void add(Order order) {
        if (order != null) {
            if (orders == null) {
                orders = new HashSet<>();
            }
            orders.add(order);
            order.setCustomer(this);
        }
    }
	
	
	
	
	}