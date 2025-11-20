package com.ujjwal.ITC_Order_Delivery_System_02May;

public class Chef extends Thread 
{
	 private Restaurant restaurant;
	 
	 
	 public Chef(Restaurant restaurant) 
	 {
		super();
		this.restaurant = restaurant;
	}


	@Override
	public void run()
	 {
		
		restaurant.prepareOrder();
	}
}
