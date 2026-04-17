package com.myntra.service;

import java.util.List;

import com.myntra.entity.ProductEntity;
import com.myntra.request.ProductRequest;
import com.myntra.request.ProductResponse;

public interface IProductService {

	public ProductResponse createproduct(ProductRequest productRequest);
	public List<ProductEntity> getAllProducts();
	public	List<ProductEntity> getSearchedProducts(String productName);
	
}
