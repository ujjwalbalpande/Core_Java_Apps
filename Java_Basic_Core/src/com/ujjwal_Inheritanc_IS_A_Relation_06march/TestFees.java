package com.ujjwal_Inheritanc_IS_A_Relation_06march;

import java.util.Scanner;

public class TestFees 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Details for Day Scholar");
		System.err.println("==================================\n");
		System.out.print(">Enter Scholar Id : ");
		int scholarId = Integer.parseInt(sc.nextLine());
		System.out.print(">Enter Name for Scholar : ");
		String name1 = sc.nextLine();
		System.out.print(">Enter Exam Fee : ");
		double examFee = sc.nextDouble();
		System.out.print(">Enter Transport Fee : ");
		double transportFee =sc.nextDouble();
		System.out.print(">Enter the total amount for pay : ");
		double amount1 = sc.nextDouble();
		
		
		DayScholar sch = new DayScholar(scholarId,name1,examFee,transportFee);
		System.out.println(sch);
		double remaning=sch.payFee(amount1);
		
		if(remaning==0)
		{
			System.out.println("All fees is clear\n" );
		}
		else
		{
			System.out.println("Remaining amount to pay is: "+remaning);
		}
		System.err.println("====================================");
		System.err.println("====================================");
		System.out.println("\nEnter the Details for Day Hosteler");
		System.err.println("====================================");
		
		System.out.print(">Enter the Hostel Id :");
		int hostelId = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Name of Hoteller: ");
		String name2 = sc.nextLine();
		
		System.out.print("Enter the Total amount for pay : ");
		double amount2 = sc.nextDouble();
		
		Hosteller hostel = new Hosteller(hostelId, name2, examFee, transportFee);
		System.out.println(hostel);
		
		double remaning1=hostel.payFee(amount2);
		if(remaning1==0)
		{
			System.out.println("All fees is clear" );
		}
		else
		{
			System.out.println("Remaining amount to pay is: "+remaning1);
		}
	
		
		sc.close();
	}

}
;;