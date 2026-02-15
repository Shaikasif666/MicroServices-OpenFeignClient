package com.vcube.ResturantService.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.ResturantService.model.Resturant;
@Repository
public interface ResturantRepo extends JpaRepository<Resturant, Integer> {

}
