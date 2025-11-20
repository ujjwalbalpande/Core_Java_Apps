package com.ujjwal_Abstract_method_And_class01April;

public class Rectangle extends Shape 
{
	double length;
	double breadth;
	
	public Rectangle(double length, double breadth)
	{
		super();
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	double getArea() 
	{
		double areaOfRectangle = this.length * this.breadth;
		return areaOfRectangle;
	}

	@Override
	void printDetails()
	{
		System.out.println("The Area of Rectangle is : "+getArea());
		
	}

}
