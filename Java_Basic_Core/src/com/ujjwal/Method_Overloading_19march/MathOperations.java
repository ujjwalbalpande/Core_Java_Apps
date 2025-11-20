package com.ujjwal.Method_Overloading_19march;

import java.text.DecimalFormat;
import java.util.Scanner;

public class MathOperations 
{

	public static void main(String[] args) 
	{
		Calculator cal = new Calculator();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Int value for Addition:");
		System.out.print("Number 1 : ");
		int num1=sc.nextInt();
		System.out.print("Number 2 : ");
		int num2=sc.nextInt();
		System.out.println("Sum of "+num1+" and "+num2+" (integer): "+cal.add(num1, num2));
		System.out.println("Enter Double value for Addition:");
		System.out.print("Number 1 : ");
		double num3=sc.nextDouble();
		System.out.print("Number 2 : ");
		double num4=sc.nextDouble();
		  
		double add = cal.add(num3, num4);
		//System.out.printf("%.2f ",add);
		DecimalFormat df =new DecimalFormat("00.000");
		System.out.println(df.format(add));
sc.close();
	}

	
		
	

}
