package com.myntra.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.myntra.entity.CartEntity;
import com.myntra.entity.CartItemEntity;
import com.myntra.entity.ProductEntity;

@Repository
public interface CartItemRepository extends CrudRepository<CartItemEntity, Integer> {

    CartItemEntity findByCartAndProduct(CartEntity cart, ProductEntity product);

}
