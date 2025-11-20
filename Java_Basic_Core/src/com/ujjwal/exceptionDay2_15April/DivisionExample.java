package com.ujjwal.exceptionDay2_15April;

import java.util.Scanner;

public class DivisionExample 
{


	public static int performDivision(int dividend ,int divisor)
	{
		int division = dividend/divisor;
		return division;
	}


	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the divident : ");
		int divident = sc.nextInt();
		System.out.print("Enter the divident : ");
		int divisor = sc.nextInt();
		try 
		{
			
			System.out.println("Result of division : "+performDivision(divident, divisor));
			
		}
		catch (Exception e) 
		{
			System.out.println("ArithmeticException caught: Division by zero: dividend = "+divident+", divisor = "+divisor);
		}
		sc.close();
	}

}
