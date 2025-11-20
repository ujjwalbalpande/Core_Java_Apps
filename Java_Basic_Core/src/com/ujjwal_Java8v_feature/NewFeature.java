package com.ujjwal_Java8v_feature;

public class NewFeature 
{
	public static void main (String [] args)
	{
		Vehicle v = null;
		v = new Car();
		v.run();
		v.horn();
		v.digitalMeter();
		System.out.println("==========================");
		v = new Bike();
		v.run();
		v.horn();
		v.digitalMeter();
	}
}
