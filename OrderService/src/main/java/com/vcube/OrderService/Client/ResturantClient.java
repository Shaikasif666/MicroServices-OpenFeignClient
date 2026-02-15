package com.vcube.OrderService.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.OrderService.response.FoodItems;
import com.vcube.OrderService.response.Resturant;

@FeignClient(name="resturant-service", url = "http://localhost:8005")
public interface ResturantClient {
	@GetMapping("/api/v1/getRes/{id}")
	Resturant getResturant(@PathVariable("id") int id);
//	@GetMapping("/api/v1/getitems/{id}")
////	List<FoodItems> getFoods(@PathVariable("id") int id);
////}
@GetMapping("/api/v1/getItem/{id}")
FoodItems getFood(@PathVariable("id") int id);
}