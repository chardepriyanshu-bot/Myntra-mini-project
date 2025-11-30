package com.project.Myntra;

public class Products {
	private String productName;
	private String productId;
	private double price;
	
	public Products() {
		this.productName="Unknown Name";
		this.productId="Unknown Id";
		this.price=100;
	}
	public Products(String productName, String productId, double price){
		setProductName(productName);
		setProductId(productId);
		setPrice(price);
	}
	public Products(String productName, String productId){
		setProductName(productName);
		setProductId(productId);
	}
	public Products(String productId){
		setProductId(productId);
	}
	
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		
		if(!(productName.isEmpty()) || !(productName.equalsIgnoreCase("null"))) {
			this.productName = productName;
		}
		else {
			System.out.println("Invalid product name. Please enter correct name.");
			System.exit(0);
		}
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		if(!(productId.isEmpty()) || !(productId.equalsIgnoreCase("null"))) {
			this.productId = productId;
		}
		else {
			System.out.println("Invalid product Id. Please enter correct id.");
			System.exit(0);
		}
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		
		if(price>0.0) {
			this.price = price;
		}
		else {
			System.out.println("Invalid product price. Please enter correct price.");
			System.exit(0);
		}
	}
	
	
}
