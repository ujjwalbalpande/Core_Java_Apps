package com.ujjwal_10Feb;
import java.util.*;

public class PrintAllEvenNumbers 
{
	public static void main (String []args ) 
	
	{
		Scanner sc =new Scanner(System.in);
		
		System.out.print("Enter the number : ");
		int number = sc.nextInt();	
		System.out.print("All Even Number Are 1 to " + number+ " : ");
	
		for(int i=1;i<=number;i++)
		{
			if(i%2==0)
			{
				System.out.print(" "+i);
			}
		}
		
		sc.close();
		
	}
	

}
