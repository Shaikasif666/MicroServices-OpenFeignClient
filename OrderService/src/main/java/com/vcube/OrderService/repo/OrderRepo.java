package com.vcube.OrderService.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vcube.OrderService.model.Order;
@Repository
public interface OrderRepo extends JpaRepository<Order, Integer> {

	
}
