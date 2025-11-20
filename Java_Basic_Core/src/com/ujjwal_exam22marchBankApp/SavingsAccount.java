package com.ujjwal_exam22marchBankApp;

public class SavingsAccount extends BankAccount
{
	protected double interestRate = 0.04;
	public static final String IFSC_CODE = "SBIHYD0000";

	public SavingsAccount(String accountHolderName, String accountNumber, double balance) 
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
		double intrest = this.balance * interestRate;
		System.out.println("Savings Account Interest RS: "+intrest);
	}

}
