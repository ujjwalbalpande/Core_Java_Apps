package com.ujjwal_Constructor_Overloading_27feb;

import java.util.Scanner;

public class SportDemo 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("\t\t\tEnter Sport Detail");
		System.out.println("\t\t\t==================");
		System.out.print("\t\t>Enter the name of Sport :");
		String name =sc.nextLine();
		System.out.print("\t\t>Enter the number of players :");
		int number =sc.nextInt();
		System.out.print("\t\t>Enter the type of Sport : ");
		String type =sc.nextLine();
		type =sc.nextLine();
		Sports sports = new Sports(name,number);
		Sports sport = new Sports(name,number,type);
		System.out.println("\t=================================================");
		System.out.println("\t\t\tSport Detail");
		System.out.println("\t\t\t=============");
		sports.displayInfo();//object 1 for 2 parameter constructor
		System.out.println("\t=================================================");
		System.out.println("\t\t\tSport Detail");
		System.out.println("\t\t\t=============");
		sport.displayInfo();//object 2 for 3 parameter constructor
		
		sc.close();   
	}

}
