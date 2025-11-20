package com.ujjwal.PredefinedFunctional_Interface09April;

import java.util.Scanner;
import java.util.function.Consumer;

public class ValueModifier
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String : ");
		String name = sc.nextLine();
		
		Consumer<String> stringConsumer = a -> System.out.println("After converting string to uppercase: "+a.toUpperCase());
		System.out.println("Original string : "+name);
		stringConsumer.accept(name);
		
		System.out.println("==================================================");
		System.out.print("Enter the Number : ");
		int number = sc.nextInt();
		
		Consumer<Integer> integerConsumer = value ->System.out.println("After squaring the integer: "+value*value);
		System.out.println("Original integer : "+number);
		integerConsumer.accept(number);
		
		sc.close();
	}
}
