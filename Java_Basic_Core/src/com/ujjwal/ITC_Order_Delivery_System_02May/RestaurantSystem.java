package com.ujjwal.ITC_Order_Delivery_System_02May;

public class RestaurantSystem 
{

	public static void main(String[] args)
	{
		Restaurant r1 = new Restaurant("KFC");
		System.out.println("Welcome to KFC Restaurant!!!");
		
		Waiter w1 = new Waiter(r1,"Fried Chicken");
		Chef cf1 = new Chef(r1);
		
		
		w1.start();
		cf1.start();
		
		
		
	}

}
