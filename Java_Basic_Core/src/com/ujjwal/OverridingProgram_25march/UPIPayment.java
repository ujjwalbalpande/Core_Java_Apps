package com.ujjwal.OverridingProgram_25march;

public class UPIPayment extends Payment
{
	@Override
	public void processPayment()
	{
		System.out.println("\tProcessing UPI payment");
	}
}
