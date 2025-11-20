package com.ujjwal_10Feb;
import java.util.*;

public class PrintTableOfAnyNumber 
{

	public static void main(String[] args) 
	{
		System.out.println("\t\tPrint table of Any number\t\t");
		System.out.println("\t\t=========================\t\t");
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the number : ");
		int number =sc.nextInt();
		
		System.out.println("\t\t-:Table of "+number+" is given below :-\t\t");
		
		for(int i=1;i<=10;i++)
		{
			System.out.println("\t\t\t" +number+ " X "+i+" = " +(number*i)+"\t\t");
		}
		sc.close();

	}

}
