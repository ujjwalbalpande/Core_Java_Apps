package com.ujjwal_04Feb;

import java.util.Scanner;

public class AreaOfACylinder {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		
		final double Pi =3.14;
		
		System.out.print("Enter the value of radius: ");
		double radius =sc.nextDouble();
		
		System.out.print("Enter the value of height: ");
		double height =sc.nextDouble();
		
		double areaOfACylinder=(2*Pi *radius*height) + (2*Pi*radius*radius);
		
		System.out.print("The total surface area of a cylinder : "+areaOfACylinder);
		
		sc.close();
	}

}
