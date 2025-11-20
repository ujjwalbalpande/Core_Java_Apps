package com.ujjwal.customExceptionDay2;

import java.util.Scanner;

public class ATM 
{

	public static void main(String[] args) throws InvalidAmountException, InsufficientFundsException, AccountNotFoundException
	{
		
		Scanner sc = new Scanner(System.in);
		BankAccount bank[]=null;
		Customer cust[]=null;	
		while(true)
		{
			
		System.out.println("\t\tWELCOME TO MY BANK");
		System.out.println("\t\t===================");
		System.out.println("\t\t1. Account Opening");
		System.out.println("\t2)Deposit");
		System.out.println("\t3)Withdraw ");
		System.out.println("\t4)Transfer ");
		System.out.println("\t5)Loan Application");
		System.out.println("\t6)Check Balance");
		System.out.println("\t7)Exit");
		System.out.println("Enter above Option :");
		int option = Integer.parseInt(sc.next());
		switch(option)
		{
		case 1:
			System.out.println("Enter How many Account You want to create :");
			int updater=sc.nextInt();
			bank=new BankAccount[updater];
			cust=new Customer[updater];
			for(int i=0; i<bank.length; i++)
			{
				System.out.println("Enter Customer Name :");
				String custName=sc.next();
				System.out.println("Enter Intial balance to deposit :");
				Double custBal=sc.nextDouble();
				int acNo= (int)(Math.random()*99999999);
				
				BankAccount form1=new BankAccount(acNo, custBal);
				Customer cu=new Customer(custName, form1);
				bank[i]=form1;
				cust[i]=cu;
				System.out.println("=========Account Details============");
				System.out.println("Customer Name :"+cust[i].name);
				System.out.println("Customer Account No :"+cust[i].getAccountSub().getAccount());
				System.out.println("Current Balance :"+cust[i].getAccountSub().getBalance());
				
			}
			
			
			
			
			break;
		case 2:
			try
			{
				System.out.println("Enter Account No :");
				long acNo=sc.nextInt();
				boolean flag=false;
				for(Customer b:cust)
				{
					if(b.getAccountSub().getAccount()==acNo)
					{
						flag=true;
						System.out.println("Enter Amount to Deposit :");
						double depAmt=sc.nextInt();
						b.getAccountSub().deposite(depAmt);
						System.out.println("=========Account Details============");
						System.out.println("Customer Name :"+b.name);
						System.out.println("Customer Account No :"+b.getAccountSub().getAccount());
						System.out.println("Current Balance :"+b.getAccountSub().getBalance());
						
					}
				}
				if(flag==false)
				{
					System.out.println("invalid Account no");
				}
				
			}
			catch(InvalidAmountException e)
			{
				System.err.println(e.getMessage());
			}
			
			break;
		case 3:
			
			try
			{
				System.out.println("Enter Account No :");
				long acNo=sc.nextInt();
				boolean flag=false;
				for(Customer b:cust)
				{
					if(b.getAccountSub().getAccount()==acNo)
					{
						flag=true;
						System.out.println("Enter Amount to Withdraw :");
						double depAmt=sc.nextInt();
						b.getAccountSub().withdraw(depAmt);
						System.out.println("=========Account Details============");
						System.out.println("Customer Name :"+b.name);
						System.out.println("Customer Account No :"+b.getAccountSub().getAccount());
						System.out.println("Current Balance :"+b.getAccountSub().getBalance());
						
					}
				}
				if(flag==false)
				{
					System.out.println("invalid Account no");
				}
				
			}
			catch(InvalidAmountException |InsufficientFundsException e)
			{
				System.err.println(e.getMessage());
			}
			
			break;
		case 4:
			try
			{
				System.out.println("Enter Account No :");
				long acNo=sc.nextInt();
				boolean flag=false;
				for(Customer b:cust)
				{
					if(b.getAccountSub().getAccount()==acNo)
					{
						flag=true;
						System.out.println("Enter Amount to Transfer :");
						double depAmt=sc.nextInt();
						//b.getAccountSub().transfer(, depAmt);
						System.out.println("=========Account Details============");
						System.out.println("Customer Name :"+b.name);
						System.out.println("Customer Account No :"+b.getAccountSub().getAccount());
						System.out.println("Current Balance :"+b.getAccountSub().getBalance());
						
					}
				}
				if(flag==false)
				{
					System.out.println("invalid Account no");
				}
				
			}
			catch(InvalidAmountException e)
			{
				System.err.println(e.getMessage());
			}
			
			
			break;
		case 5:
			try
			{
				System.out.println("Enter Account No :");
				long acNo=sc.nextInt();
				boolean flag=false;
				for(Customer b:cust)
				{
					if(b.getAccountSub().getAccount()==acNo)
					{
						flag=true;
						System.out.println("Enter Amount to Apply for Loan :");
						double depAmt=sc.nextInt();
						b.getAccountSub().applyForLoan(depAmt);
						System.out.println("=========Account Details============");
						System.out.println("Customer Name :"+b.name);
						System.out.println("Customer Account No :"+b.getAccountSub().getAccount());
						System.out.println("Current Balance :"+b.getAccountSub().getBalance());
						
					}
				}
				if(flag==false)
				{
					System.out.println("invalid Account no");
				}
				
			}
			catch(InvalidAmountException  e)
			{
				System.err.println(e.getMessage());
			}
			
			break;
		case 6:
			System.out.println("----------------Customer Bank Detail----------------");
			System.out.println("");
			break;
		case 7:
			System.out.println("Exited!!");
			System.exit(0);
			default: System.out.println("invalid Option");
			
		}

	}
	}

}
