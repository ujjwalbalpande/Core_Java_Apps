package com.ujjwal.ITC_Order_Delivery_System_02May;

public class Waiter extends Thread
{
	  private Restaurant restaurant; 
	  private String orderName;
	  
	public Waiter(Restaurant restaurant,String op) 
	{
		super();
		this.restaurant = restaurant;
		this.orderName = op;
//		acceptOrder(orderName);
	}
	public void acceptOrder(String orderName)
	{
		this.orderName=orderName;
		
	}
	
	@Override
	public void run()
	{
//		acceptOrder("Fried Chicken");
		restaurant.placeOrder(orderName);
//		System.out.println("Waiter: Serving the fried chicken");
	}
	  
}
