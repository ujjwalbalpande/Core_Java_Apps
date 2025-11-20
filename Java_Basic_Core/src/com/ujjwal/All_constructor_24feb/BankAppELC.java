package com.ujjwal.All_constructor_24feb;

import java.util.*;
public class BankAppELC
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name : ");
        String name = sc.nextLine();
        System.out.print("Anumber : ");
        int aNumber = sc.nextInt();
        System.out.print("Balance : ");
        double balance = sc.nextDouble();
        System.out.print("Deposite : ");
        double deposite = sc.nextDouble();
        System.out.print("Withdraw : ");
        double withdraw = sc.nextDouble();

        BLC bank = new BLC(name,aNumber,balance);
        bank.deposit(deposite);
        bank.withdraw(withdraw);
        bank.printBalance();    
        sc.close();

    }
}
class BLC
{
    String accountHolderName;
    int accountNumber;
    double balance;

    BLC()
    {
        this.accountHolderName = null;
        this.accountNumber = 0;
        this.balance = 0.0;
    }
     BLC(String accountHolderName)
    {
        this.accountHolderName = accountHolderName;
        this.accountNumber = 0;
        this.balance = 0.0;
    }
     BLC(String accountHolderName,int accountNumber, double balance)
    {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
void deposit(double amount)
{
    if (amount<=0)
    {
        System.err.println("Error : please enter positive number of amount.....");
    }
    else
    {
        this.balance = this.balance + amount;
       //System.out.println("The total deposit amount : "+this.balance);
    }
}
void withdraw(double amount)
{
    if(amount>balance)
    {
        System.err.println("Error: Unsufficient Balance.");
    }
    else if (amount<=0)
    {
        System.err.println("Error : please enter positive number of amount.....");
    }
    else
    {
        this.balance = this.balance - amount;
        //System.out.println("The total amount After deposite : "+this.balance);
    }
    
}
void printBalance()
{	
	System.err.println("\t========================================\t");
	System.err.println("\t\t\t-:Detail:-\t");
	System.err.println("\t========================================\t");
    System.out.println("the account holder's name : "+accountHolderName);
    System.out.println("account number : "+accountNumber);
    System.out.println("Current balance."+ balance);
    
}

}