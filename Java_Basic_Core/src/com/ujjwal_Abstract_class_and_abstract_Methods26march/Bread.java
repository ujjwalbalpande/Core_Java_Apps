package com.ujjwal_Abstract_class_and_abstract_Methods26march;

public class Bread extends Food
{
	int tastyScore = 8;
	String type = "Vegetarian";
	
	public Bread(double protin, double fats, double carbs) 
	{
		this.protin=protin;
		this.fats=fats;
		this.carbs=carbs;
		this.tastyScore=7;
		
	}

	@Override
	public void getNutrients()
	{
		System.out.println("Bread is "+type);
		System.out.println("A Slice of bread has "+this.protin+"gms of protein,"+this.fats+"gms of fats and "+this.carbs+"gms of carbohydrate.");
		System.out.println("Taste: "+tastyScore);

	}

}
