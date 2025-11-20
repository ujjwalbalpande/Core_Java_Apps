package com.ujjwal.Shopping_Mall_Discount_20march;

public class Customer 
{
	protected String name;

	public Customer(String name) 
	{
		super();
		if(name==null||name.isEmpty())
		{
			System.err.println("Error: Customer name cannot be empty.");
			System.exit(0);
		}
		else
		{
			this.name = name;
			
		}
		
	}
	public void calculateBill(double ...prices) 
	{
		double total_amount=0;
		for(double price : prices)
		{
			if(price<=0)
			{
				System.err.println(" Error:price is negative.");
				System.exit(0);
			}
			else
			{
				total_amount+=price;
			}
			
		}
		System.out.println("***Welcome to Hyderabad Mall***");
		System.out.println("================================");
		System.out.println("Customer : "+name);
		System.out.println("Total cost: Rs. "+total_amount);
		
	}

}
