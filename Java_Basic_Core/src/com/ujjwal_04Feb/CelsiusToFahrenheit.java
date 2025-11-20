package com.ujjwal_04Feb;

import java.util.Scanner;

public class CelsiusToFahrenheit {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the value in Fahrenheit : ");
		float Celsius =sc.nextFloat();
		
		float  Fahrenheit=((9*Celsius)/5)+32;

		
		System.out.println("Convert Celsius to Fahrenheit is : "+ Fahrenheit +"*F");
		
		sc.close();

	}

}
