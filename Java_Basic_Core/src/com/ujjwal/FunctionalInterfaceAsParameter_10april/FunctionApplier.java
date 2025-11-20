package com.ujjwal.FunctionalInterfaceAsParameter_10april;

import java.util.Scanner;
import java.util.function.Function;

public class FunctionApplier
{

	public static int applyFunction(int num , Function<Integer,Integer> function)
	{
		return function.apply(num);
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Original value :");
		int number4 =sc.nextInt();
		System.out.print("Enter the number of addition : ");
		int number = sc.nextInt();
		System.out.print("Enter the number for multiply : ");
		int number2 = sc.nextInt();
		System.out.print("Enter the number for Subtraction : ");
		int number1 = sc.nextInt();
		Function<Integer,Integer> add = num ->num + number;
		Function<Integer,Integer> subtract = num ->num - number1;
		Function<Integer,Integer> multiply = num -> num * number2;
		
		System.out.println("===============================================");
		
		System.out.println("Original value : "+number4);
		System.out.println("After adding "+number+": "+applyFunction(number4, add));
		System.out.println("After multiplying by "+number2+": "+applyFunction(number4, multiply));
		System.out.println("After subtracting "+number1+": "+applyFunction(number4, subtract));
		
		sc.close();
	 

	}

}
