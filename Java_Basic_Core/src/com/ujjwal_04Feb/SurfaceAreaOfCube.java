package com.ujjwal_04Feb;
import java.util.*;
public class SurfaceAreaOfCube {

	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter the value of side : ");
		double side =sc.nextDouble();
		
		double areaOfACube=6*side*side;
		System.out.println("The curved surface area of a cube : "+areaOfACube);
		sc.close();
		 

	}

}
