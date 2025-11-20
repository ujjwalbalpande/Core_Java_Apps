package com.ujjwal.Abstractmethod_Day2_02April;

import java.util.Scanner;

public class ProductStore 
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Select Product Type: ");
		System.out.println("1. Digital Product  ");
		System.out.println("2. Physical Product ");
		int option = Integer.parseInt(sc.next());
		switch(option)
		{
		case 1:
			System.out.print("Enter Digital Product Name :");
			String name = sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter Product Price :");
			double price = sc.nextDouble();
			System.out.print("Enter Product Category :");
			String cat = sc.nextLine();
			cat = sc.nextLine();
			System.out.print("Enter Product License Key :");
			String licen = sc.nextLine();

			System.out.print("Enter Product discount :");
			double discount = sc.nextDouble();
			System.out.print("Digital Product : ");
			ProductShop product = null;
			product = new DigitalProduct(name, price, cat, licen);
			product.applyDiscount(discount);
			System.err.println(product);
			break;
		case 2:
			System.out.print("Enter Physical Product Name :");
			name = sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter Product Price :");
			price = sc.nextDouble();
			System.out.print("Enter Product Category :");
			cat = sc.nextLine();
			cat = sc.nextLine();
			System.out.print("Enter Physical Product Name :");
			double weight = sc.nextDouble();
			System.out.print("Enter Product discount :");
			discount = sc.nextDouble();
			System.out.print("Physical Product: ");
			PhysicalProduct physical = new PhysicalProduct(name, price, cat, discount);
			physical.applyDiscount(discount);
			System.err.println(physical);
			break;
			
		}
		sc.close();
	}

}
