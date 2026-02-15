package com.vcube.OrderService.response;

import lombok.Data;

@Data
public class FoodItems {
	
	Integer id;
	String name;
	double price;
	private Resturant resturant;
}
