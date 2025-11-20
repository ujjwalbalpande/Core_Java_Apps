package com.ujjwal_zoo_management_system_10march;

public class Dog1 extends Mammal 
{
	private String  breed;

	public Dog1(String name, boolean hasFur, String breed) 
	{
		super(name, hasFur);
		this.breed = breed;
	}

	public String getBreed() 
	{
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	@Override
	public String toString() {
		return "Dog Details:\n=============\nBreed = " + breed + "\nHas Fur = " + (isHasFur()?"yes":"No") + "\nName = " + getName();
	}

	
	
	
}
