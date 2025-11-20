//write a Java program to calculate compound interest for 3 years? 
// Formula- amount=principle*((1+rate/100)*(1+rate/100)*(1+rate/100));

package com.ujjwal_04Feb;
import java.util.*;

public class CompoundInterest {

	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter the value of Principle : ");
		double principle =sc.nextDouble();
		
		System.out.print("Enter the value of Rate : ");
		double rate =sc.nextDouble();
		
		double amount=principle*((1+rate/100)*(1+rate/100)*(1+rate/100));

		
		System.out.print("The total compound interest for 3 years : "+amount);
	
		sc.close();
		
	}

}
