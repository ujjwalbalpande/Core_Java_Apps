package com.ujjwal.Shopping_Mall_Discount_20march;

public class VIPCustomer extends Customer
{
	protected double discountRate = 15.0;

	public VIPCustomer(String name) 
	{
		super(name);
		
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
		System.out.println("================================");
		System.out.println("Customer: ");
		System.out.println("Total cost: Rs."+total_bill);
		System.out.println("Discount : Rs."+discount);
		System.out.println("Final amount : Rs."+finalRate);
	}
	
	

}
