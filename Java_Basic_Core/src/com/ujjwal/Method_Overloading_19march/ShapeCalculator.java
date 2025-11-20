package com.ujjwal.Method_Overloading_19march;

public class ShapeCalculator 
{
	public int calculateArea(int sideLength)
	{	int area_of_a_square=0;
		if(sideLength>=0)
		{
			  area_of_a_square =sideLength * sideLength;
			
		}
		else
		{
			System.err.println("Invalid Case: Negative side length for square.");
			System.exit(0);
		}
		return area_of_a_square;
		
	}
	public int calculateArea(int length, int width)
	{
		int  area_of_a_rectangle=0;
		if(length>=0 && width>=0)
		{
			area_of_a_rectangle= length * width;
			
		}
		else
		{
			System.err.println("Error: Length and width must be non-negative.");
			System.exit(0);
		}
			
		return area_of_a_rectangle;
	}
	public double calculateArea(double radius)
	{
		final double PI =22/7;
		double area_of_a_circle = PI * radius*radius;
		return area_of_a_circle;
	}
}
