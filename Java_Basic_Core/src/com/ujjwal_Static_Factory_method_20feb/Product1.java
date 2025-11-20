package com.ujjwal_Static_Factory_method_20feb;

import java.util.Scanner;

public class Product1
{
	int productId;
	String productName;
	double price;
	int quantity;
	
	public Product1(int productId, String productName, double price, int quantity) 
	{
		
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Product1 [productId=" + productId + ", productName=" + productName + ", price=" + price + ", quantity="+ quantity + "]";
	}
	public static Product1 createProduct()
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Id of Product :");
		int id = sc.nextInt();
		System.out.print("Enter the Name of Product :");
		String name = sc.nextLine();
		System.out.print("Enter the Price of Product :");
		double price = sc.nextDouble();
		System.out.print("Enter the Quantity of Product :");
		int quantity = sc.nextInt();
		
		Product1 pro = new Product1(id,name,price,quantity);
		return pro;
	}
	
}
