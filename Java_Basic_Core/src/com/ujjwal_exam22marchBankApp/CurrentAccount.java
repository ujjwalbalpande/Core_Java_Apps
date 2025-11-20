package com.ujjwal_exam22marchBankApp;

public class CurrentAccount extends BankAccount
{
	protected double overdraftLimit = 5000.0;
	public static final String IFSC_CODE = "SBIHYD0000";

	public CurrentAccount(String accountHolderName, String accountNumber, double balance) 
	{
		super(accountHolderName, accountNumber, balance);
		
	}
	@Override
	public void displayAccountDetails()
	{
		System.out.println("Account Holder: "+accountHolderName);
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance RS : "+balance);
		System.out.println("IFSC CODE : "+IFSC_CODE );
				
				
	}
	public void calculateInterest()
	{
		System.out.println("Current accounts do not earn interest.");
	}
	public void checkOverdraftLimit()
	{
		System.out.println("Overdraft limit RS :"+overdraftLimit);
	}
}
