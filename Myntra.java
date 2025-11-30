package com.project.Myntra;

public class Myntra {
	
	public void searchProductByName(Products[] products,String productName) {
		
		if((productName.isEmpty()) || (productName.equalsIgnoreCase("null"))) {
			System.out.println("Invalid product name. Please enter correct name.");
			return;
		}
		boolean isFound=false;
		for(Products product:products) {
			if(product.getProductName().equalsIgnoreCase(productName)) {	
				isFound=true;
				break;
			}
		}
		if(isFound) {
			System.out.println("Product is available.");
		}
		else {
			System.out.println("Product is not available");
		}
	}
	
	public void searchProductById(Products[] products,String productId) {
		
		if((productId.isEmpty()) || (productId.equalsIgnoreCase("null"))) {
			System.out.println("Invalid product id. Please enter correct id.");
			return;
		}
		boolean isFound=false;
		for(Products product:products) {
			if(product.getProductId().equalsIgnoreCase(productId)) {	
				isFound=true;
				break;
			}
		}
		if(isFound) {
			System.out.println("Product is available.");
		}
		else {
			System.out.println("Product is not available");
		}
	}
}
