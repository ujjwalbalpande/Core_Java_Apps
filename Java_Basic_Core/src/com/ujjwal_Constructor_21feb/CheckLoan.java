package com.ujjwal_Constructor_21feb;

public class CheckLoan {

	public static void main(String[] args)
	{
		Loan loan = new Loan(1000,5,3);
		System.out.println("Principal: " + loan.getPrincipal());
        System.out.println("Interest Rate: " + loan.getInterestRate() + "%");
        System.out.println("Duration: " + loan.getDurationMonths() + " months");

        
        System.out.println("Monthly Payment: " + loan.calculateMonthlyPayment());
		
		

	}

}
