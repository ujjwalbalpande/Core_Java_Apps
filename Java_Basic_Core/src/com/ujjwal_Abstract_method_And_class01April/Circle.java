package com.ujjwal_Abstract_method_And_class01April;

public class Circle extends Shape
{
	double radius ;
	
	public Circle(double radius) 
	{
		super();
		this.radius = radius;
	}

	@Override
	double getArea()
	{
		double PI =22/7;
		double areaOfCircle = PI * this.radius * this.radius;
		return areaOfCircle;
	}

	@Override
	void printDetails() 
	{
		System.out.println("Area of Circle is : "+getArea());
	}

}
