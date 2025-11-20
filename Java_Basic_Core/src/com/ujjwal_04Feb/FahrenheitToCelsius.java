package com.ujjwal_04Feb;

import java.util.*;
public class FahrenheitToCelsius {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value in Fahrenheit : ");
		float Fahrenheit =sc.nextFloat();
		
		float Celsius=(Fahrenheit-32)*5/9;
		
		System.out.println("Convert Fahrenheit To Celsius is : "+ Celsius +"*C");
		
		sc.close();
		
	}

}
