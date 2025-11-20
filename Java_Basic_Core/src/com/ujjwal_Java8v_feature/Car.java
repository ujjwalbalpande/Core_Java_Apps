package com.ujjwal_Java8v_feature;

public class Car implements Vehicle 
{

	@Override
	public void run() 
	{
		System.out.println("Car is running...");

	}

	@Override
	public void horn() 
	{
		System.out.println("Car has horn...");

	}
	public void digitalMeter()
	{
		System.out.println("Car has Digital meter...");
	}

}
