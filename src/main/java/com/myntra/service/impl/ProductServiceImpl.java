package com.myntra.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myntra.entity.InventryEntity;
import com.myntra.entity.PriceEntity;
import com.myntra.entity.ProductEntity;
import com.myntra.logging.BaseLogger;
import com.myntra.repository.ProductRepository;
import com.myntra.request.ProductRequest;
import com.myntra.request.ProductResponse;
import com.myntra.service.IProductService;

@Service
public class ProductServiceImpl extends BaseLogger implements IProductService {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public ProductResponse createproduct(ProductRequest productRequest) {
		String productname = productRequest.getProductName();
		String productdescription = productRequest.getDescription();
		int price = productRequest.getPrice();
		int qty = productRequest.getQty();

		InventryEntity inventryEntity = new InventryEntity();
		inventryEntity.setAvaliable_qty(qty);
		inventryEntity.setStatus("Updated");

		PriceEntity priceEntity = new PriceEntity();
		priceEntity.setPrice(price);
		priceEntity.setCurrencyCode("Rupee");
		priceEntity.setStatus("Completed");

		ProductEntity productEntity = new ProductEntity();
		productEntity.setProductName(productname);
		productEntity.setProductDescription(productdescription);
		productEntity.setStatus("InProgress");

		inventryEntity.setProductEntity(productEntity);
		priceEntity.setProductEntity(productEntity);
		productEntity.setInventryEntity(inventryEntity);
		productEntity.setPriceEntity(priceEntity);

		ProductEntity productEntity2 = productRepository.save(productEntity);
		Integer productIDD = productEntity2.getProductID();
//		System.out.println("productId::: " + productIDD);
		 logger.info("productId::: "+productIDD);
		ProductResponse response = new ProductResponse();

		if (productIDD != null) {
			response.setId(productIDD);
			response.setConfirmMsg("Your Product was uploaded please wait for review from team");
		} else {
			response.setId(productIDD);
			response.setConfirmMsg("Unable to upload the product");
		}

		return response;
	}

	@Override
	public List<ProductEntity> getAllProducts() {
		return (List<ProductEntity>) productRepository.findAll();
	}

	@Override
	public List<ProductEntity> getSearchedProducts(String productName) {
		if (productName == null || productName.trim().isEmpty()) {
			throw new IllegalArgumentException("Please enter product name");
		}
		return productRepository.findByProductNameContainingIgnoreCase(productName);
	}

}
