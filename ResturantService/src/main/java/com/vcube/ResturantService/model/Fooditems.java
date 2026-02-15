package com.vcube.ResturantService.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="fooditems61")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fooditems {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer id;
	String name;
	double price;
	
	
	@ManyToOne
	@JoinColumn(name="resturant_id", referencedColumnName= "id")
	private Resturant resturant;
}
