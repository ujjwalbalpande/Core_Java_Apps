package com.ujjwal_Abstract_method_And_class01April;

import java.util.Scanner;

public class ShapeTesting {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("***Different Shape Area Calculator***");
		System.out.println("=====================================");
		System.out.println("Click on below option for calculate area:-");
		System.out.println("1) Area of Rectangle");
		System.out.println("2) Area of Circle");
		System.out.println("3) Area of Triangle");
		System.out.println("=======================================");
		System.out.print("Enter you choice :");
		
		int option = sc.nextInt();
		
		switch(option)
		{
		case 1:
			System.out.print("Enter the length : ");
			double l = sc.nextDouble();
			System.out.print("Enter the height : ");
			double h = sc.nextDouble();
			
			Shape shape = new Rectangle(l, h);
			shape.printDetails();
			break;
		case 2:
			System.out.print("Enter the Radius : ");
			double radius = sc.nextDouble();
			Circle circle = new Circle(radius);
			circle.printDetails();
			break;
		case 3:
			System.out.print("Enter the Base : ");
			double base = sc.nextDouble();
			System.out.print("Enter the Height : ");
			double height = sc.nextDouble();
			Triangle triangle = new Triangle(base, height);
			triangle.printDetails();
			break;
		default:
			System.out.print("Invalid option");
			
			
		}
		sc.close();
		

	}

}
