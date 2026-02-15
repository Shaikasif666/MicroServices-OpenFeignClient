package com.vcube.ResturantService.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.ResturantService.model.Fooditems;
@Repository
public interface FoodItemRepo extends JpaRepository<Fooditems, Integer> {

	List<Fooditems>findByResturantId(Long resturantId);
}
