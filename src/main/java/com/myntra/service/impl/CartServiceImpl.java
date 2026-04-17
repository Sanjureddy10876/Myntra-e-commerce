package com.myntra.service.impl;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myntra.entity.CartEntity;
import com.myntra.entity.CartItemEntity;
import com.myntra.entity.ProductEntity;
import com.myntra.repository.CartItemRepository;
import com.myntra.repository.CartRepository;
import com.myntra.repository.ProductRepository;
import com.myntra.service.CartService;

@Service
public class CartServiceImpl implements CartService{

	  @Autowired
	    private ProductRepository productRepository;

	    @Autowired
	    private CartRepository cartRepository;

	    @Autowired
	    private CartItemRepository cartItemRepository;

	    @Override
	    public void addToCart(int productId, int quantity) {

	        ProductEntity product = productRepository.findById(productId)
	                .orElseThrow(() -> new RuntimeException("Product not found"));

	        CartEntity cart = getOrCreateCart();

	        
	        CartItemEntity existingItem = cartItemRepository
	                .findByCartAndProduct(cart, product);

	        if (existingItem != null) {
	            existingItem.setQuantity(existingItem.getQuantity() + quantity);
	            cartItemRepository.save(existingItem);
	        } else {
	            CartItemEntity item = new CartItemEntity();
	            item.setCart(cart);
	            item.setProduct(product);
	            item.setQuantity(quantity);
	            cartItemRepository.save(item);
	        }
	    }

	    @Override
	    public CartEntity getCart() {

	        CartEntity cart = getOrCreateCart();

	        
	        if (cart.getItems() != null) {
	            List<CartItemEntity> filteredItems = cart.getItems()
	                    .stream()
	                    .filter(item ->
	                            item.getProduct() != null &&
	                            item.getProduct().getInventryEntity() != null &&
	                            item.getProduct().getInventryEntity().getAvaliable_qty() > 0
	                    )
	                    .collect(Collectors.toList());

	            cart.setItems(filteredItems);
	        }

	        return cart;
	    }

	    private CartEntity getOrCreateCart() {

	        List<CartEntity> carts = (List<CartEntity>) cartRepository.findAll();

	        if (carts.isEmpty()) {
	            CartEntity cart = new CartEntity();
	            return cartRepository.save(cart);
	        }

	        return carts.get(0);
	    }
	    @Override
		public void deleteItemFromCart(int productId) {
	    	
	    	CartEntity cart = getOrCreateCart();
	    Iterator<CartItemEntity> iterator =cart.getItems().iterator();
	    while (iterator.hasNext()) {
			CartItemEntity item = iterator.next();
			if(item.getProduct().getProductID()==productId) {
				iterator.remove();
				item.setCart(null);
			}
		}
	    cartItemRepository.deleteById(productId);
	    cartRepository.save(cart);
	    	
	    }
}