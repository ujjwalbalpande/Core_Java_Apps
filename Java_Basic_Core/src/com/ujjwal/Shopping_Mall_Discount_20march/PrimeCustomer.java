package com.ujjwal.Shopping_Mall_Discount_20march;

import java.util.Iterator;

public class PrimeCustomer extends Customer
{
	protected double discountRate = 10.0;

	public PrimeCustomer(String name, double discountRate) 
	{
		super(name);
		this.discountRate = discountRate;
	}
	public void calculateBill(double... prices) 
	{
		double total_bill=0;
			
		for (double price : prices) 
		{
			if(price<=0)
			{
				System.err.println("  Item price cannot be negative.");
				System.exit(0);
			}
			else
			{
				total_bill += price;
			}
		}
		double discount = total_bill /discountRate;
		double finalRate = total_bill - discount;
		System.out.println("***Welcome to Hyderabad Mall***");
		System.out.println("================================");System.out.println("Customer: ");
		System.out.println("Total cost: Rs."+total_bill);
		System.out.println("Discount : Rs."+discount);
		System.out.println("Final amount : Rs."+finalRate);
		
		
	}
}
