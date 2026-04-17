package com.myntra.controller;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myntra.entity.CartEntity;
import com.myntra.entity.ProductEntity;
import com.myntra.logging.BaseLogger;
import com.myntra.request.ProductRequest;
import com.myntra.request.ProductResponse;
import com.myntra.service.CartService;
import com.myntra.service.IOrderService;
import com.myntra.service.IProductService;       

@Controller
public class ProductController extends BaseLogger{


	@Autowired
	private CartService cartService;

	@Autowired
	private IOrderService iOrderService;

	@Autowired
	private IProductService iProductService;

	@PostMapping("products")
	public String createproduct(@ModelAttribute ProductRequest productRequest, Model model) {
		ProductResponse response = iProductService.createproduct(productRequest);
		model.addAttribute("response", response);
		return "Product-confirm";
	}

	@GetMapping("getAllProducts")
	public String getAllProducts(Model model) {
		List<ProductEntity> productList = iProductService.getAllProducts();

		List<ProductEntity> availableProducts = productList.stream()
				.filter(p -> p.getInventryEntity() != null && p.getInventryEntity().getAvaliable_qty() > 0)
				.collect(Collectors.toList());
        logger.info("Controller started");
		model.addAttribute("productList", availableProducts);
		return "Product-confirm";
	}

	@GetMapping("searchProducts")
	public String getSearchedProduct(@RequestParam(value = "searchProductByName", required = false) String name,
			Model model) {
		List<ProductEntity> products = iProductService.getSearchedProducts(name);
		List<ProductEntity> availableProducts = products.stream()
				.filter(n -> n.getInventryEntity() != null && n.getInventryEntity().getAvaliable_qty() > 0)
				.collect(Collectors.toList());
		model.addAttribute("productList", availableProducts);
		return "Product-confirm";
	}

	@PostMapping("/addToCart")
	public String addProductToCart(@RequestParam("productId") int productId, @RequestParam("quantity") int quantity,
			Model model) {

		cartService.addToCart(productId, quantity);

		List<ProductEntity> productList = iProductService.getAllProducts();
		List<ProductEntity> availableProducts = productList.stream()
				.filter(p -> p.getInventryEntity() != null && p.getInventryEntity().getAvaliable_qty() > 0)
				.collect(Collectors.toList());
		model.addAttribute("productList", availableProducts);
		model.addAttribute("message", " Product added to cart!");

		return "Product-confirm";
	}

	@GetMapping("/viewCart")
	public String viewCart(Model model) {
		CartEntity cart = cartService.getCart();
		model.addAttribute("cartItems", cart.getItems());
		return "Cart-products";
	}

	@PostMapping("placeOrder")
	public String placeOrder(Model model) {
		iOrderService.placeOrder();
		model.addAttribute("message", "Order placed successfully!");
		return "Order-success";
	}

	@PostMapping("removeItem")
	public String deleteCartItem(@RequestParam("productId") int productId) {
		cartService.deleteItemFromCart(productId);
		return "Cart-products";
	}
}
