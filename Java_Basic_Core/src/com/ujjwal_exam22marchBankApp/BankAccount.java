package com.ujjwal_exam22marchBankApp;

public class BankAccount 
{
	protected String accountHolderName;
	protected String accountNumber ;
	protected double balance;
	public static final String IFSC_CODE = "SBIHYD0000";
	
	public BankAccount(String accountHolderName, String accountNumber, double balance) 
	{
		super();
		if(accountHolderName ==null || accountHolderName.isEmpty())
		{
			System.out.println("Account holder name cannot be empty.");
			System.exit(0);
		}
		else
		{
			this.accountHolderName = accountHolderName;
		}
		if(accountNumber ==null || accountNumber.isEmpty())
		{
			System.out.println("Account number cannot be empty.");
			System.exit(0);
		}
		else
		{
			this.accountNumber = accountNumber;
		}
		if(balance <= 0)
		{
			System.out.println("Balance cannot be negative.");
			System.exit(0);
		}
		else
		{
			this.balance = balance;
		}
		
	}
	public void calculateInterest()
	{
		System.out.println("generic message regarding Bank interest");
	}
	public void displayAccountDetails()
	{
		System.out.println("Account Holder: "+accountHolderName);
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance RS : "+balance);
		System.out.println("IFSC CODE : "+IFSC_CODE );
				
				
	}
	
}
