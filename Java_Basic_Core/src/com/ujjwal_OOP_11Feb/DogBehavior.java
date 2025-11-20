package com.ujjwal_OOP_11Feb;

public class DogBehavior {

	public static void main(String[] args) 
	{
		DogAnimal dog1 =new DogAnimal();
		dog1.dogName="Jackey";
		dog1.dogHeight=3.5;
		dog1.age=1;
		
		System.out.println("-:Information about Dog is :-");
		System.out.println("=============================");
		
		dog1.getDogInformation();
		dog1.bark();
		
		System.out.println("=========================");
		
		DogAnimal dog2 =new DogAnimal();
		dog2.dogName="Rockey";
		dog2.dogHeight=2.8;
		dog2.age=2;
		
		dog2.getDogInformation();
		dog2.bark();

	}

}
