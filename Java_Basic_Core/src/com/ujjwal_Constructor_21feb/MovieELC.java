package com.ujjwal_Constructor_21feb;

import java.util.Scanner;

public class MovieELC {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the name of movie : ");
		String name =sc.nextLine();
		System.out.println("Enter the release date of movie : ");
		int year =sc.nextInt();
		System.out.println("Enter the name of movie : ");
		String gener =sc.nextLine();
		gener =sc.nextLine();
		
		Movie movie =new Movie(name,year,gener);
		
		//String mov = 

	}

}
