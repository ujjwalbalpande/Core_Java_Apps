package com.ujjwal_exam22marchBankApp;

import java.util.Scanner;

public class BankApplication 
{

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Please select the Account Type :");
		System.out.println("\t1) Saving Account");
		System.out.println("\t2) Current Account");
		System.out.println("\t3) Fixed Deposit Account");
		System.out.println("Please enter the type of account you want to open [1/2/3] : ");
		int choice = Integer.parseInt(sc.next());
		switch(choice)
		{
		case 1:
			System.out.print("Enter account Holder Name :");
			String name = sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter account Number :");
			String number = sc.nextLine();
			System.out.print("Enter the Amount :");
			int bal = sc.nextInt();
			BankAccount bank = new SavingsAccount(name, number, bal);
			bank.displayAccountDetails();
			bank.calculateInterest();
		break;
		
		case 2:
			System.out.print("Enter account Holder Name :");
			name = sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter account Number :");
			number = sc.nextLine();
			System.out.print("Enter the Amount :");
			bal = sc.nextInt();
			CurrentAccount bank2 = new CurrentAccount(name, number, bal);
			bank2.displayAccountDetails();
			bank2.calculateInterest();
			bank2.checkOverdraftLimit();
		break;
		case 3:
			System.out.print("Enter account Holder Name :");
			name = sc.nextLine();
			name = sc.nextLine();
			System.out.print("Enter account Number :");
			number = sc.nextLine();
			System.out.print("Enter the Amount :");
			bal = sc.nextInt();
			System.out.print("Enter the deposit term [For How many years you want to deposit] :");
			int deposit = sc.nextInt();
			FixedDepositAccount fix = new FixedDepositAccount(name, number, bal, deposit);
			fix.displayAccountDetails();
			fix.calculateInterest();
			break;
		default:
			System.out.println("***Invalid option***");
			
		}
		sc.close();

	}

}
