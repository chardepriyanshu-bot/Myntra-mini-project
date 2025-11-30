package com.project.Myntra;

import java.util.Scanner;
public class TestMyntra {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter product name:");
		String productName=sc.nextLine();
		
		System.out.println("Enter product id:");
		String productId=sc.nextLine();
		
		System.out.println("Enter product name:");
		double price=Double.parseDouble(sc.nextLine());
		
		Products product=new Products(productName,productId,price);
		sc.close();
	}
}
