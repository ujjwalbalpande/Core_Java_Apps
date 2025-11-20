package com.ujjwal.OverridingProgram_25march;

public class CreditCardPayment extends Payment 
{   
	@Override
	public void processPayment()
	{
		System.out.println("\tProcessing credit card payment...");
	}
}
