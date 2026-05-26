package com.arunit.binding;

public class OrderNum {
	private String id;
	private String price;
	private String email;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Order [id=" + id + ", price=" + price + ", email=" + email + "]";
	}
	
	

}























