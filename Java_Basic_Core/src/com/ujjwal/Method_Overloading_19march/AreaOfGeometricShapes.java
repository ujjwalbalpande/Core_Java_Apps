package com.ujjwal.Method_Overloading_19march;

import java.util.Scanner;

public class AreaOfGeometricShapes {

	public static void main(String[] args) 
	{
		ShapeCalculator  cal = new ShapeCalculator ();
		Scanner sc = new Scanner(System.in);
		System.out.println("#Calculate area of Square : ");
		System.out.print("Enter the Value of Side : ");
		int side = sc.nextInt();
		System.out.println("Area of Square with side "+side+" is :"+cal.calculateArea(side));
		System.out.println("===============================================");
		System.out.println("#Calculate area of Rectengle : ");
		System.out.print("Enter the Value of Length: ");
		int length = sc.nextInt();
		System.out.print("Enter the Value of Width: ");
		int width = sc.nextInt();
		System.out.println("Area of Rectengle with length "+length+" and width "+width+" is :"+cal.calculateArea(length, width));
		System.out.println("===============================================");
		System.out.println("#Calculate area of Circle : ");
		System.out.print("Enter the Value of Radius : ");
		double radius = sc.nextDouble();
		System.out.println("Area of Square with side "+side+" id :"+cal.calculateArea(radius));
		sc.close();
		
	}

}
