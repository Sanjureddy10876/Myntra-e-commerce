package com.myntra.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.myntra.entity.InventryEntity;
import com.myntra.entity.ProductEntity;

@Repository
public interface ProductRepository extends CrudRepository<ProductEntity, Integer>{

    List<ProductEntity> findByProductNameContainingIgnoreCase(String productName);

	void save(InventryEntity inv);

}
