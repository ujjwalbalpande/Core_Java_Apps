package com.ujjwal_multithreading_Sycronized_0April;

public class Car implements Runnable
{

	String name;
	PetrolPump petrolPump;
	
	public Car(String name, PetrolPump petrolPump)
	{
		super();
		this.name = name;
		this.petrolPump = petrolPump;
	}

	@Override
	public void run()
	{
		petrolPump.refillCar(name);
		
	}

}
