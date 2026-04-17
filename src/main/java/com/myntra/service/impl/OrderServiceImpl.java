package com.myntra.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myntra.entity.CartEntity;
import com.myntra.entity.CartItemEntity;
import com.myntra.entity.InventryEntity;
import com.myntra.entity.OrderEntity;
import com.myntra.entity.OrderItemEntity;
import com.myntra.entity.ProductEntity;
import com.myntra.logging.BaseLogger;
import com.myntra.repository.CartRepository;
import com.myntra.repository.OrderRepository;
import com.myntra.repository.ProductRepository;
import com.myntra.service.CartService;
import com.myntra.service.IOrderService;

@Service
public class OrderServiceImpl extends BaseLogger implements IOrderService {



	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private CartService cartService;

 

	@Override
	public void placeOrder() {
				
		  CartEntity cart = cartService.getCart(); // get current cart

	        List<CartItemEntity> cartItems = cart.getItems();

	        if (cartItems == null || cartItems.isEmpty()) {
	            throw new RuntimeException("Cart is empty");
	        }

	        OrderEntity order = new OrderEntity();
	        order.setUserId(cart.getUserId());
	        logger.info("Order Entity", order);

	        int total = 0;

	        List<OrderItemEntity> orderItems = new ArrayList<>();

	        for (CartItemEntity cartItem : cartItems) {

	            ProductEntity product = cartItem.getProduct();

	            int qty = cartItem.getQuantity();
	            int price = product.getPriceEntity().getPrice();

	            // Calculate total
	            total += price * qty;

	            // Reduce inventory
	            InventryEntity inv = product.getInventryEntity();


	           

	            
	            for (CartItemEntity item : cartItems) {

	                //
//	                if (inv.getAvaliable_qty() < qty) {
//	                    throw new RuntimeException("Not enough stock for " + item.getProduct());
//	                }
	                if (inv.getAvaliable_qty() < qty) {
	                	 logger.warn("Stock low for product: {}", inv.getAvaliable_qty());
	                }

	                //
	                int newQty =inv.getAvaliable_qty() - qty;
	                inv.setAvaliable_qty(newQty);
	                // 
	                if (newQty == 0) {
	                    inv.setStatus("OUT_OF_STOCK");
	                } else {
	                	   logger.error("New Quantity: {}", newQty);
	                    inv.setStatus("AVAILABLE");
	                }
	                productRepository.save(inv);
	            }
	            
	            

	            // Create order item
	            OrderItemEntity orderItem = new OrderItemEntity();
	            orderItem.setOrder(order);
	            orderItem.setProduct(product);
	            orderItem.setQuantity(qty);
	            orderItem.setPrice(price);

	            orderItems.add(orderItem);
	        }

	        order.setTotalAmount(total);
	        order.setItems(orderItems);

	        // Save order
	        orderRepository.save(order);

	        // CLEAR CART
	        cart.getItems().clear();
	        cartRepository.save(cart);
	}


}
