package com.ujjwal_OOP_12feb;

public class ProductDetail
{

	public static void main(String[] args)
	{
		Product product1 =new Product();
		System.out.println("-:Product Details :- ");
		
		product1.setProductData();
		product1.getProductInfo();
		
		System.out.println("=======================================");
		
		Product product2 =new Product();
		product2.setProductData();
		product2.getProductInfo();

	}

}
