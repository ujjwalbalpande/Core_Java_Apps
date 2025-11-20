package com.ujjwal.OverridingProgram_25march;

import java.util.Scanner;

public class PaymentProcessing 
{

	public static void paymentGateway(Payment... payments) 
	{
		for (Payment payment : payments)
		{
			payment.processPayment();
		}
		
	}
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("\t\tPayment Options");
		System.out.println("\t\t===============");
		System.out.println("\t\t\t1) Credit Card Payment");
		System.out.println("\t\t\t2) Debit Card Payment");
		System.out.println("\t\t\t3) UPI Payment");
		System.out.print("\tChoose option for payment mode : ");
		int option = sc.nextInt();
		
		switch(option)
		{
			case 1:
			{
				paymentGateway(new CreditCardPayment());
				break;
			}
			case 2:
			{
				paymentGateway(new DebitCardPayment());
				break;
			}
			case 3:
			{
				paymentGateway(new UPIPayment());
				break;
			}
			default:
			{
				System.err.println("\t\t***Invalid Payment Mode***");
				break;
			}
		
		}
		
		sc.close();
		

	}

}
