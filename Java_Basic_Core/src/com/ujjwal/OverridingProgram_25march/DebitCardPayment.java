package com.ujjwal.OverridingProgram_25march;

public class DebitCardPayment extends Payment 
{
	@Override
	public void processPayment()
	{
		System.out.println("\tProcessing Debit Card payment...");
	}
}
