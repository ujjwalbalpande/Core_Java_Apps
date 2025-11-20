package com.ujjwal.ExceptionDay3_17April;
import java.util.Scanner;
public class ArrayStoreException1 {

	public static void storeObjects()
	{
		int size=5;
		Object arr[]= new String[size];
		//Scanner sc = new Scanner(System.in);
		arr[0]="hello";
		arr[1]="ujjwal";
		arr[2]="java";
		
		System.out.println("Objects stored successfully.\n"
				);
			
	}
	public static void main(String [] args)
	{
		try
		{
			storeObjects();
		}
		catch(ArrayStoreException e)
		{
			e.printStackTrace();
		}
	}
}
