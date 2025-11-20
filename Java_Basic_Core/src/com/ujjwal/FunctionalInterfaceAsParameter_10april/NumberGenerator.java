package com.ujjwal.FunctionalInterfaceAsParameter_10april;

import java.util.Random;
import java.util.Scanner;
import java.util.function.Supplier;

public class NumberGenerator 
{
	public static int generateRandomNumber (int min, int max )
	{
		Supplier<Integer> randomSupplier = ()->
		{
			Random random = new Random();
			return random.nextInt(min,max);
		};
		return randomSupplier.get();
	}

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Minimum Range : ");
		int num1=sc.nextInt();
		System.out.print("Enter Maximum Range : ");
		int num2=sc.nextInt();
		
		System.out.println(generateRandomNumber(num1, num2));
		sc.close();
	}

}
