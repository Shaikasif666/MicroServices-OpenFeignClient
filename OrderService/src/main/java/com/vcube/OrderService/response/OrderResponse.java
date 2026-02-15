package com.vcube.OrderService.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {
	String customerName;
	Resturant resturant;
	FoodItems fooditems;
	
	
}
