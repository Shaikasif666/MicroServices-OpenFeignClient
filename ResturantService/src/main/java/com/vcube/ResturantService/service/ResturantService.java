package com.vcube.ResturantService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.vcube.ResturantService.model.Resturant;
import com.vcube.ResturantService.repo.ResturantRepo;

@Service
public class ResturantService {
    @Autowired
	ResturantRepo resturantRepo;
	
	public Resturant createResturant(Resturant resturant){
		return resturantRepo.save(resturant);
	}
	public Resturant getResturantInfo(int id){
		
		return resturantRepo.findById(id).orElseThrow();
		
	}

}
