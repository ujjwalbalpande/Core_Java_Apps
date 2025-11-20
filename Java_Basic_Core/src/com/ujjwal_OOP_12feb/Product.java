package com.ujjwal_OOP_12feb;
import java.util.*;
public class Product 
{
	int productId ;
	String productName ;
	double productPrice ;
	
	
	public void setProductData()
	{
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter the product Id : ");
		productId = sc.nextInt();
		System.out.print("Enter the product Name : ");
		productName = sc.nextLine();
		productName = sc.nextLine();
		System.out.print("Enter the product Price: ");
		productPrice = sc.nextDouble();
		sc.close();
		
	}
	public void getProductInfo()
	{
		System.out.println("----------------------------------");
		System.out.println("The product Id is : "+productId);
		System.out.println("The Name product is : "+productName);
		System.out.println("The Price product is : "+productPrice);
		
	}


}
