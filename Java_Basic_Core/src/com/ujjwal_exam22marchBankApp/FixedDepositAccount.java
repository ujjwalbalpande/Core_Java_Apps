package com.ujjwal_exam22marchBankApp;

public class FixedDepositAccount extends BankAccount
{
	protected double interestRate = 6.5;
	public static final String IFSC_CODE = "SBIHYD0000";
    protected int depositTerm;
	public FixedDepositAccount(String accountHolderName, String accountNumber, double balance,
			int depositTerm) 
	{
		super(accountHolderName, accountNumber, balance);
		if(depositTerm<=0)
		{
			System.out.println("DepositTerm can't be negative.");
		}
		else
		{
			this.depositTerm = depositTerm;
		}
		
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
		double interest = (balance * interestRate *depositTerm)/100;
		System.out.println("Fixed Deposit Interest for "+depositTerm+" years RS :"+interest);
	}
    
	
    
}
