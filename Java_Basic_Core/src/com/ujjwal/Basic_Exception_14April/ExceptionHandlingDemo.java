package com.ujjwal.Basic_Exception_14April;

import java.util.Scanner;

public class ExceptionHandlingDemo 
{
	public static void handleExceptions( String str)
	{
		
		try 
		{
			if(str.equals("null"))
			str=null;
			System.out.println("Length of the input string: 1"+str.length());
			int length = Integer.parseInt(str);     
			System.out.println("Converted number : "+str);
		} 
		catch (NumberFormatException e)
		{
			System.out.println("NumberFormatException :Invalid input, not a number. ");
			System.out.println(e);
			e.printStackTrace();
		}
		catch (NullPointerException e) 
		{
			System.out.println("NullPointerException: Attempted to operate on a null object. ");
			System.out.println(e);
			e.printStackTrace();
		}
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string to convert to an integer: ");
		String str = sc.nextLine();
		
		handleExceptions(str);
		sc.close();
	}
}
