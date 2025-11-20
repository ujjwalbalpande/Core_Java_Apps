package com.ujjwal_OOP_11Feb;

public class DogAnimal 
{ 
	String dogName;
	double dogHeight;
	int age;
	
	public void getDogInformation() 
	{
		
		System.out.println("The Dog Name is : "+dogName);
		System.out.println("The Dog Height is : "+dogHeight);
		System.out.println("The Dog Age is : "+age);
	}
	public void bark()
	{
		System.out.println("The dog " +dogName+ " is barking on Strangersss");
	}
}
