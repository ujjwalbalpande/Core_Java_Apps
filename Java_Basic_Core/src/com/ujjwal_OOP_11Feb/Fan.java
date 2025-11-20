package com.ujjwal_OOP_11Feb;

public class Fan 
{
	String nameOfFan;
	String nameOfCoil;
	int numberOfWings;
	
	public void switchOn() 
	{
		System.out.println("The "+nameOfFan+" Fan is ON Mode!!");
		System.out.println("The "+nameOfFan+" Fan is having "+nameOfCoil+" comapny Coils");
		System.out.println("The "+nameOfFan+" Fan having "+numberOfWings+" of wings");
	}
	
	public void switchOff() 
	{
		System.out.println("The " +nameOfFan+ "is currently Off Mode Now!!");
		
	}

}
