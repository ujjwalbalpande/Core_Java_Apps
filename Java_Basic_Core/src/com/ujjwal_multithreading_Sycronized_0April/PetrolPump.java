package com.ujjwal_multithreading_Sycronized_0April;

public class PetrolPump 
{
	public synchronized void refillCar(String carName)
	{
		System.out.println(carName+" started refilling...");
		try
		{
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(carName+" completed refilling!");
	}
	
}
