package com.ujjwal.Shopping_Mall_Discount_20march;

public class GeneralCustomer extends Customer 
{

	public GeneralCustomer(String name) 
	{
		super(name);
		
	}
	@Override
	 public void calculateBill(double... prices) 
	{
		super.calculateBill(prices);
		System.out.println("Discount: No discount for regular customers.");
	
	}

}
