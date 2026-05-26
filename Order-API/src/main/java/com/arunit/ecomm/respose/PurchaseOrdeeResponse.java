package com.arunit.ecomm.respose;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PurchaseOrdeeResponse {
	
	private String razorpayOrderId;
	private String orderStatus;
	private String orderTrackingNum;

}
