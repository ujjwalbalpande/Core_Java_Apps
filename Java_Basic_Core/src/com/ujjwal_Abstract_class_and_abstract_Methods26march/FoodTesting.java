package com.ujjwal_Abstract_class_and_abstract_Methods26march;

import java.util.Scanner;

public class FoodTesting 
{

	public static void main(String[] args) 
	{  	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of food item");
		int n=sc.nextInt();
		Food f=null;
		System.out.println("Number of food item:"+n);
		for(int i=1;i<=n;i++)
		{
		System.out.print("Enter your food Type(Egg or Bread):");
		String type=sc.next();
		if(type.equalsIgnoreCase("Bread")) 
		{
		f=new Bread(4.0,1.1,14.0);
		f.getNutrients();
		}
		if(type.equalsIgnoreCase("Egg"))
		{
			f=new Egg(5.0,1.1,14.0);
			f.getNutrients();
			}
		}
		System.out.print("Enter the quantity of protine:");
		Double protin = sc.nextDouble();
		System.out.print("Enter the quantity of fats: ");
		Double fat = sc.nextDouble();
		System.out.print("Enter the quantity of Carbs: ");
		Double carbs = sc.nextDouble();
		sc.close();
		
	}

}
