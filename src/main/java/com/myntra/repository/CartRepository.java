package com.myntra.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.myntra.entity.CartEntity;

@Repository
public interface CartRepository extends CrudRepository<CartEntity, Integer> {

	CartEntity findByUserId(int userId);
	
	
}
