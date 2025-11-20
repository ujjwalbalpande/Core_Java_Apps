package com.ujjwal.PredefinedFunctional_Interface09April;

import java.util.Scanner;
import java.util.function.Function;

public class FunctionApplier
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String name = sc.nextLine();
		Function<String,Integer> getStringLength = string -> string.length();
		System.out.println("String length of "+name +" is "+getStringLength.apply(name));
		System.out.println("====================================");
		System.out.print("Enter the Number : ");
		int num = sc.nextInt();
		Function<Integer,Double> divideAndFormat = number -> number/2.0;
		System.out.println("Result of dividing "+num+" by 2 : "+divideAndFormat.apply(num));
		sc.close();
	}

}
