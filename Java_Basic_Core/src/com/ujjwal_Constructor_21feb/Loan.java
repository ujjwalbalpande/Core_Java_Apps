package com.ujjwal_Constructor_21feb;

public class Loan 
{
	private double principal;
	private double interestRate;
	private int durationMonths;
	
	public Loan(double principal, double interestRate, int durationMonths)
	{
		super();
		if(principal<0)
		{
		System.err.println("Error :Enter positive value only.");
		}
		else
		{
			this.principal = principal;
		}
		if(interestRate<0)
		{
		System.err.println("Error :Enter positive value only.");
		}
		else
		{
			this.interestRate = interestRate;
		}
		if(durationMonths<0)
		{
		System.err.println("Error :Enter positive value only.");
		}
		else
		{
			this.durationMonths = durationMonths;
		}
		
	} 
	public  double calculateMonthlyPayment()
	{
		double monthlyRate = interestRate / 12 / 100;
		 return (principal * monthlyRate) /12;
	}
	public double getPrincipal()
	{
		return principal;
	}
	public void setPrincipal(double principal)
	{
		this.principal = principal;
	}
	public double getInterestRate() 
	{
		return interestRate;
	}
	public void setInterestRate(double interestRate) 
	{
		this.interestRate = interestRate;
	}
	public int getDurationMonths()
	{
		return durationMonths;
	}
	public void setDurationMonths(int durationMonths) 
	{
		this.durationMonths = durationMonths;
	}
	
	

}
