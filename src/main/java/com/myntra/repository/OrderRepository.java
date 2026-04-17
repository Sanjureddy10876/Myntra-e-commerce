package com.myntra.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.myntra.entity.CartItemEntity;
import com.myntra.entity.OrderEntity;

@Repository
public interface OrderRepository extends CrudRepository<CartItemEntity, Integer>{

	void save(OrderEntity order);

	
}
