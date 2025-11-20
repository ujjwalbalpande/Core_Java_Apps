package com.ujjwal.customExceptionDay2;

public class BankAccount implements Bank
{
	  private long accountNumber ;
	  private double balance;
	  

	public BankAccount(long accountNumber, double balance)
	{
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

	@Override
	public void deposite(double amount) throws InvalidAmountException 
	{
	if(amount <=0)
	{
		throw new InvalidAmountException("Amount must be Positive");
		}
	
	else
	{
	  this.balance+=amount;
	  System.out.println(" Balance should increase by "+this.balance);
	}
	}

	@Override
	public void withdraw(double amount) throws InsufficientFundsException, InvalidAmountException 
	{
		if(amount>this.balance)
		{
			throw new InsufficientFundsException("Not enough Balance");
		}
		else if(amount<=0)
		{
			throw new InvalidAmountException("Amount must be Positive");
		}
		else
		{
			this.balance-=amount;
			System.out.println("Withdraw successfully!!");
		}
	}

	@Override
	public void transfer(BankAccount toAccount, double amount)
			throws InsufficientFundsException, AccountNotFoundException, InvalidAmountException {
		if(amount <=0)
		{
			throw new InvalidAmountException("Amount must be Positive");
		}
		else if (toAccount == null) {
			throw new AccountNotFoundException("Account is null!!");
		}
		else if (this.balance <amount) 
		{
			throw new InsufficientFundsException("Not enough Balance");
		}
		else
		{
			toAccount.balance +=amount;
			this.balance-=amount;
			System.out.println("Amount Transfer Successfully!!");
			
		}
		
	}

	@Override
	public void applyForLoan(double amount) throws LoanNotAllowedException, InvalidAmountException {
		
		if(amount>200000)
		{
			throw new LoanNotAllowedException("Loan applicable only for 2 Lac!!");
		}
		else if(amount<=0)
		{
			throw new InvalidAmountException("Amount must be Positive");
		}
		else
		{
			System.out.println("You can apply for loan.");
		}
		
	}

	public long getAccount()
	{
		return accountNumber;
	}
	@Override
	public double getBalance() {
		
		return this.balance;
	}

}
