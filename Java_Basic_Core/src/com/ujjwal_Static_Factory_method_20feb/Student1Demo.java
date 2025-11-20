package com.ujjwal_Static_Factory_method_20feb;
import java.util.*;
public class Student1Demo 
{
	public static void main(String [] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of object you want to create : ");
		int numberOfObj =sc.nextInt();
		
		for(int i=1;i<=numberOfObj;i++)
		{
			Student1 student=Student1.createStudent();
			System.out.println(student);
		}
		
	}

}
