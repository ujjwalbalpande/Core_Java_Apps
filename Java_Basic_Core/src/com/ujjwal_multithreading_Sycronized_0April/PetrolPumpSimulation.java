package com.ujjwal_multithreading_Sycronized_0April;

public class PetrolPumpSimulation
{
	public static void main(String[] args)
	{
		PetrolPump pump = new PetrolPump();
		Car[] cars = {new Car("Hundai", pump),new Car("Tata", pump),new Car("Maruti", pump)};
		Thread[]threads=new Thread[cars.length];
		for(int i=0;i<cars.length;i++) {
			threads[i]=new Thread(cars[i]);
		}
		for(int i=0;i<cars.length;i++) {
			threads[i].start();
			try {
				threads[i].join();
			} catch (InterruptedException e) {
			
				e.printStackTrace();
			}
		}
	}
}
