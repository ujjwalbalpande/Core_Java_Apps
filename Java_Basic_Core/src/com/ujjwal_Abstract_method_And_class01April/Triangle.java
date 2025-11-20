package com.ujjwal_Abstract_method_And_class01April;

public class Triangle extends Shape 
{
	 double base;  
	 double height;
	 
	public Triangle(double base, double height) 
	{
		super();
		this.base = base;
		this.height = height;
	}

	@Override
	double getArea() 
	{
		double areaOfTriangle = (this.base * this.height)/2;
		return areaOfTriangle;
	}

	@Override
	void printDetails()
	{
		System.out.println("Area Of Triangle is : "+getArea());

	}

}
