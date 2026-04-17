package com.myntra.request;

public class ProductRequest {
	
	private String productName;
	private String description;
	private int price;
	private int qty;
	
	public ProductRequest() {
		
	}
	public ProductRequest(String productName, String description, int price, int qty) {
		super();
		this.productName = productName;
		this.description = description;
		this.price = price;
		this.qty = qty;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}

	
}
