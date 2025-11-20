package com.ujjwal.FunctionalInterfaceAsParameter_10april;

import java.util.Scanner;
import java.util.function.Consumer;

public class ValueModifier 
{

	public static void modifyValue(int num , Consumer<Integer> cons)
	{
		cons.accept(num);
	}
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number for double the original number : ");
		int num2 = sc.nextInt();
		Consumer<Integer> doubleValue = num->System.out.println("After doubling the value: "+(num2*2));
		
		System.out.println("==============================================================================");
		
		System.out.print("Enter the number for increment the original number : ");
		int num3 = sc.nextInt();
		
		Consumer<Integer> incrementBy = num1-> System.out.println("After incrementing the value by "+num3 +": ");
		System.out.println("Enter Number :");
		
		int number=sc.nextInt();
		System.out.println("Original Value: "+number);
		
		modifyValue(number, doubleValue);
		modifyValue(number, incrementBy);
		sc.close();
		

	}

}
