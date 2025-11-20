package com.ujjwal.PredefinedFunctional_Interface09April;

import java.util.Scanner;
import java.util.function.Predicate;


public class NumberTester
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		Predicate <Integer>isEven = a -> a%2==0;
		System.out.println(num+" is even : "+isEven.test(num));
		Predicate<Integer> isPrime = b ->
		{    
			int count=0;
			for(int i=1;i<=num;i++)
			{ 	
				
				if(num%i==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				return true;
			}
			else
			{
				return false;
			}
		};
		System.out.println(num +" is Prime number : "+isPrime.test(num));
		sc.close();
	}

}
