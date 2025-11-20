package com.ujjwal.FunctionalInterfaceAsParameter_10april;

import java.util.Scanner;
import java.util.function.Predicate;

public class CalculationLogic 
{

	public static boolean  testPredicate(int num, Predicate<Integer> p)
	{
		return p.test(num);
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number to check number is Even or not : ");
		int num = sc.nextInt();
		Predicate<Integer> isEven = a->a%2==0;
		System.out.println("Given number "+num+" is Even :"+testPredicate(num,isEven));
		
		System.out.println("==========================================================");
		
		System.out.print("Enter number to check number is Greater than 10 or not : ");
		int num1 = sc.nextInt();
		Predicate<Integer> isGreaterThanTen = b-> b>10 ;
		System.out.println("Given number "+num1+" is Greater than 10 : "+testPredicate(num1,isGreaterThanTen));
		
		System.out.println("==========================================================");
		
		System.out.print("Enter number to checke number is Prime or not : ");
		int num2 = sc.nextInt();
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
		System.out.println("Given number is "+num2+" is Prime : "+testPredicate(num2,isPrime));
		sc.close();
 
	}

}
