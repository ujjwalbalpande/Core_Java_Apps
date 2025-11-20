package com.ujjwal_Abstract_class_and_abstract_Methods26march;

public class Egg extends Food
{

	String type = "Non vegetarian";
	public Egg(double protin, double fats, double carbs) 
	{
		this.protin=protin;
		this.fats=fats;
		this.carbs=carbs;
		this.tastyScore=7;
		
	}

	@Override
	public void getNutrients() 
	{
		
		System.out.println("Egg is "+type);
		System.out.println("An Egg has "+this.protin+"gms of protein "+this.fats+"gms of fat and "+this.carbs+"gms of carbohydrate.");
		System.out.println("Taste: "+tastyScore);	
	}

}
