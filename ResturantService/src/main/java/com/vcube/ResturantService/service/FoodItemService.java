package com.vcube.ResturantService.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.ResturantService.model.Fooditems;
import com.vcube.ResturantService.repo.FoodItemRepo;
@Service
public class FoodItemService {

    @Autowired
	FoodItemRepo fooditemrepo;
	
    public Fooditems findById(int id){
        return fooditemrepo.findById(id).orElseThrow();
    }
	public Fooditems createFoodItems(Fooditems fooditems) {
	return	fooditemrepo.save(fooditems);
	}
	
	public List<Fooditems> findByResturantId(long rid){
		return fooditemrepo.findByResturantId(rid);
	}
	
}
