package com.vcube.OrderService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.OrderService.Client.ResturantClient;
import com.vcube.OrderService.model.Order;
import com.vcube.OrderService.repo.OrderRepo;
import com.vcube.OrderService.response.FoodItems;
import com.vcube.OrderService.response.OrderResponse;
import com.vcube.OrderService.response.Resturant;

@RestController
public class OrderController {
	@Autowired
	private OrderRepo orderRepo;
	@Autowired
	private ResturantClient resturantclient;
	
	@PostMapping
	public Order PlaceOrder(@RequestBody Order order) {
		return orderRepo.save(order);
	}
	@GetMapping("/{id}")
	public ResponseEntity<OrderResponse> getOrderDetails(@PathVariable("id")int id){
		Order order = orderRepo.findById(id).orElseThrow();
		
		Resturant resturant =resturantclient.getResturant(order.getResturantId());
		
		FoodItems selected = resturantclient.getFood(order.getFoodItemId());
	//	return ResponseEntity.ok(new OrderResponse());
		return ResponseEntity.ok(new OrderResponse(order.getCustomerName(), resturant, selected));
	}
}
