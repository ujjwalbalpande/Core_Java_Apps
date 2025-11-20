package com.ujjwal_Abstract_method_And_class01April;

public class AnimalBehavior 
{
	public static void getAnimal(Animal animal)
	{
		if(animal instanceof Lion)
		{
			Lion lion=(Lion)animal;
			lion.roam();
			lion.roar();
		}
		else if(animal instanceof Dog)
		{
			Dog dog=(Dog)animal;
			dog.roam();
			dog.bark();
			
		}
	}

	public static void main(String[] args)
	{
		Lion lion = new Lion();
		getAnimal(lion);
		Dog dog = new Dog();
		getAnimal(dog);
	}
	
	

}
