package com.ujjwal.Basic_Exception_14April;

import java.util.Scanner;

public class SimpleExceptionDemo
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		try
		{
			System.out.print("Enter the first number(a) : ");
			int num1 = sc.nextInt();
			System.out.print("Enter the first number(b) : ");
			int num2 = sc.nextInt();
			System.out.println("You entered a = "+num1+" and b = "+num2);
			
		}
		catch (Exception e) 
		{
			System.out.println("An InputMismatchException occurred. ");
			System.out.println("Message : "+e.getMessage()); 
			System.out.println("String representation : "+e.toString()); 
			System.out.println("Stack trace:");
			e.printStackTrace();

		}
		sc.close();

	}

	

}
