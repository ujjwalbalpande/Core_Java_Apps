package com.ujjwal.Shopping_Mall_Discount_20march;

import java.util.Scanner;

public class ShoppingMall 
{
		public static void generatebill(Customer cust, double... prices) 
		{
		
					System.out.println("\n\n");
					cust.calculateBill(prices);
			
	}

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Please select the Customer Type to get additional Discount :");
		System.out.println("1) General Customer");
		System.out.println("2) Prime Customer");
		System.out.println("3) VIP Customer");
		System.out.print("Please enter Customer type :");
		int choice = Integer.parseInt(sc.next());
		
		switch (choice)
		{
		case 1: 
		{
			System.out.print("Please Enter your Name :");
			String name =sc.nextLine();
			name=sc.nextLine();
			Customer cust = new GeneralCustomer(name);
			System.out.print("Enter number of Items :");
			int Items = sc.nextInt();
			double[] price=new double[Items];
			System.out.print("Please Enter the Item Name and Price :\n");
	        for(int i=0;i<Items;i++)
	        { 
	        	System.out.println("Enter the Item Name ("+(i+1)+"):");
	        	String nameOfItem = sc.nextLine();
	        	nameOfItem=sc.nextLine();
	        	System.out.println("Enter the Price of ("+(i+1)+")Item :");
	        	price[i]=sc.nextDouble();
	        }
	        
	        cust.calculateBill(price);
		}
		break;
		case 2:
		{
			System.out.print("Please Enter your Name :");
			String name =sc.nextLine();
			name=sc.nextLine();
			System.out.print("Enter number of Items :");
			int Items = sc.nextInt();
			Customer cust = new PrimeCustomer(name, Items);
			double[] price=new double[Items];
			System.out.print("Please Enter the Item Name and Price :\n");
	        for(int i=0;i<Items;i++)
	        { 
	        	System.out.println("Enter the Item Name :");
	        	@SuppressWarnings("unused")
				String nameOfItem = sc.nextLine();
	        	nameOfItem=sc.nextLine();
	        	System.out.println("Enter the Price of Item :");
	        	price[i]=sc.nextDouble();
	        }
	        cust.calculateBill(price);
		}
		break;
		case 3:
		{
			System.out.print("Please Enter your Name :");
			String name =sc.nextLine();
			name=sc.nextLine();
			Customer cust = new VIPCustomer(name);
			System.out.print("Enter number of Items :");
			int Items = sc.nextInt();
			double[] price=new double[Items];
			System.out.print("Please Enter the Item Name and Price :\n");
	        for(int i=0;i<Items;i++)
	        { 
	        	System.out.println("Enter the Item Name :");
	        	@SuppressWarnings("unused")
				String nameOfItem = sc.nextLine();
	        	nameOfItem=sc.nextLine();
	        	System.out.println("Enter the Price of Item :");
	        	price[i]=sc.nextDouble();
	        }
	        
	        cust.calculateBill(price);
	        break;
		}
		default:
		{
		System.out.println("Invalid option");
		}
		break;
		}
		sc.close();
		
	}

}
