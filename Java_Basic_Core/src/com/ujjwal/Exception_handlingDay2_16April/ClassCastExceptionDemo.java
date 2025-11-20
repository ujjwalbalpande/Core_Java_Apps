package com.ujjwal.Exception_handlingDay2_16April;

import java.util.Scanner;

public class ClassCastExceptionDemo 
{
	public static void handleClassCastException()
	{
		Scanner sc=new Scanner(System.in);
		try(sc;)
		{
//			Object ob[]= {"Placement",35,"Dude"};
			Object ob2=new ClassCastExceptionDemo();
			System.out.println("Enter Size :");
			int size=sc.nextInt();
			Object ob[]=new Object[size];
			
			for(int i=0; i<ob.length; i++)
			{
//				if(i==1)
//				{
//					System.out.println("Enter value :");
//					ob[i]=sc.nextInt();
//					
//				}
//				else
//				{
					
				System.out.println("Enter value :");
				ob[i]=sc.next();
//				}
			}
			
			
			for(Object ret:ob)
			{
				String s=(String)ret;
				System.out.println(s);
			}
		}
		catch(ClassCastException e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		handleClassCastException();
	
	}
}
;