package com.myntra.service;

import com.myntra.entity.CartEntity;

public interface CartService {
	void addToCart(int productId, int quantity);

    CartEntity getCart();
    
    void deleteItemFromCart(int productId);
}
