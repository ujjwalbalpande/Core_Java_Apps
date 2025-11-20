package com.ujjwal.customExceptionDay2;

public class Customer 
{
	 public  String name;
	 private BankAccount account;
	 
	public Customer(String name, BankAccount account) 
	{
		super();
		this.name = name;
		this.account = account;
	}

	public BankAccount getAccountSub() 
	{
		return account;
	}
	
	 
}
