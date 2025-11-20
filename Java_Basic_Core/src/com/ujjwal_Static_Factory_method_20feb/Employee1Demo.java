package com.ujjwal_Static_Factory_method_20feb;

import java.util.Scanner;

public class Employee1Demo
{

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		
		System.out.print("Enter the number of object  : ");
		
		int noOfObj=sc.nextInt();
		
		for(int i=1;i<=noOfObj;i++)
		{
			Employee1 emp = Employee1.createEmployee();
			System.out.println(emp);
			System.out.println("==============================");
		}

	}

}
