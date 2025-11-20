package com.ujjwal.Exception_handlingDay2_16April;

import java.util.Scanner;

public class CalculateArea 
{
	public static double calculateArea(double length , double breadth )
	{
		double areaOfRectangle = length * breadth;
		return areaOfRectangle;
	}

	@SuppressWarnings("resource")
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the length : ");
		double num1 = sc.nextDouble();
		System.out.print("Enter the breadth : ");
		double num2 = sc.nextDouble();
		try 
		{
			
			double area =calculateArea(num1, num2);
			if(num1<0 || num2<0) { throw new IllegalArgumentException("IllegalArgumentException caught: Dimensions must be positive: length="+num1+", width="+num2);}
			System.out.println("Area of rectangle with length "+num1+" and width "+num2+" is: "+area);
		}
		catch(IllegalArgumentException e)
		{
			System.out.println(e.getMessage());
		}
		
		sc.close();
	}

}
