package com.ujjwal.paymentApp;

import java.util.Scanner;

public class PaymentELC 
{

	public static void main(String[] args) 
	{
		Payment pay = new Payment();
		Scanner sc = new Scanner(System.in);
		System.out.println("\t_|------------------------------------------------------------|_");
		System.out.println("\t|\t\t\t--|Payment Menu|--\t\t\t|");
		System.out.println("\t|---------------------------------------------------------------|");
		System.out.println("\t|\t-:Please select any one Payment Method from the Menu:-\t|"); 
		System.out.println("\t|\t-----------------------------------------------------\t|"); 
	    System.out.println("\t|\t->1) Payment by using Cash\t\t\t\t|" );
	    System.out.println("\t|\t->2) Payment by using Credit Card\t\t\t|");
	    System.out.println("\t|\t->3) Payment by using Debit Card\t\t\t|");
		System.out.println("\t|---------------------------------------------------------------|");
		
		System.out.print("\t|->Please enter your Payment choice [1/2/3]: ");
		int choice =sc.nextInt();
	
		switch(choice)
		{
		case 1:
			System.out.print("\t|->Enter the amount you want to pay through cash : ");
			double amount=sc.nextDouble();
			System.out.println("\t|---------------------------------------------------------------|");
			pay.makePayment(amount);
			break;
		case 2:
			System.out.print("\t|\t->Enter your name : ");
			String name=sc.next();
			sc.nextLine();
			System.out.print("\t|\t->Enter your 16 digit Credit Card Number : ");
			String creditNumber=sc.nextLine();
//			if(creditNumber.length()!=16)
//			{
//				System.out.println("\t|---------------------------------------------------------------|");
//				System.err.println("\t|\tPlease enter 16 digit of card number......\t\t|");
//				System.out.println("\t|---------------------------------------------------------------|");
//
//				System.exit(0);
//			}
			
			System.out.print("\t|\t->Enter your Payment Amount : ");
			amount=sc.nextDouble();
			System.out.println("\t=================================================================");
			pay.makePayment(name, creditNumber, amount);
			break;
		case 3:
			System.out.print("\t|\t->Enter your 16 digit Debit Card Number : ");
			String debitNumber=sc.nextLine();
			debitNumber=sc.nextLine();
			System.out.print("\t|\t->Enter your Payment Amount : ");
			amount=sc.nextDouble();
			System.out.println("\t|================================================================");
			pay.makePayment(debitNumber, amount);
			break;
			default:
				System.err.println("\t\t***#Select Invalid Choice#****");
			
		}
		sc.close();
	}

}
