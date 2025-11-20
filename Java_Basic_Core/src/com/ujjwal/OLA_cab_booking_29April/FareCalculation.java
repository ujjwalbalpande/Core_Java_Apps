package com.ujjwal.OLA_cab_booking_29April;

public class FareCalculation extends Thread 
{
	@Override
	public void run()
	{
		System.out.println("Calculating estimated fare...");
		try 
		{
			Thread.sleep(1500);
			System.out.println("Estimated fare: RS.135.75 ");
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		super.run();
	}
}
