package com.vcube.ResturantService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.ResturantService.model.Fooditems;
import com.vcube.ResturantService.model.Resturant;
import com.vcube.ResturantService.service.FoodItemService;
import com.vcube.ResturantService.service.ResturantService;

@RestController
@RequestMapping("api/v1")
public class ResturantController {
	@Autowired
	ResturantService resturantservice;
	@Autowired
	FoodItemService fooditemservice;
	
	
	@GetMapping("getItem/{id}")
	Fooditems getSingleItem(@PathVariable int id){
	    return fooditemservice.findById(id);
	}
	@PostMapping("addRes")
	Resturant createResturantInfo(@RequestBody Resturant resturant) {
		return resturantservice.createResturant(resturant);
	}
	@GetMapping("getRes/{id}")
	Resturant getResturantInfo(@PathVariable int id) {
		return resturantservice.getResturantInfo(id);
	}
	@PostMapping("addItems")
	Fooditems addFoodItems(@RequestBody Fooditems fooditems) {
		return fooditemservice.createFoodItems(fooditems);
	}
	@GetMapping("getitems/{id}")
	List<Fooditems>getFoodItems(@PathVariable int id){
		return fooditemservice.findByResturantId(id);
	}
}
