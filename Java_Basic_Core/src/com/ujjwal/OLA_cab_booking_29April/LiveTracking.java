package com.ujjwal.OLA_cab_booking_29April;

public class LiveTracking extends Thread 
{
	@Override
	public void run()
	{
		int num = 20;
		
		for(int i=1 ; i<=5 ; i++)
		{
			try 
			{
				Thread.sleep(3000);
			}
			catch (InterruptedException e)
			{
				e.printStackTrace();
			}
			System.out.println("Updating ride location... "+num*i+"% completed");
		}
		System.out.println("Ride completed!!!!");
		super.run();
	}
}
;