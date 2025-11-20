package com.ujjwal.paymentApp;

public class Payment 
{
	public void makePayment(double amount) 
	{
		if(amount<=0) 
		{
			System.err.println("\t\tPlease enter positive amount......");
		}
		else
		{
			if(this.validateAmount(amount))
			{
				System.out.println("\t|\t>Processing payment via Cash...\t\t\t\t|");
				System.out.println("\t|\t>Amount Paid RS : "+amount+"\t\t\t\t|");
				System.out.println("\t|\t>Payment Successful!!!\t\t\t\t\t|");
				System.out.println("\t|_______________________________________________________________|");

			}
			
		}
		
	}
	
	private boolean validateAmount(double amt)
	{
		if(amt>=0)
		{
			return true;
			
		}
		else
		{
			return false;
		}
		
	}
	public void makePayment(String cardHolderName, String creditCardNumber,double amount) 
	{
		if(!CardNumber(creditCardNumber)) 
		{
			System.err.println("Please enter 16 digit of card number......");
		}
		else
		{
			   if(this.validateAmount(amount)) {
				   System.out.println("\t|\t>Processing payment via Credit Card...\t\t\t|");
				   System.out.println("\t|\t>Card Holder: "+cardHolderName+"\t\t\t\t\t|");
				   System.out.println("\t|\t>Card Number: "+maskCardNumber(creditCardNumber)+"\t\t\t\t|");
				   System.out.println("\t|\t>Amount Paid RS : "+amount+"\t\t\t\t|");
				   System.out.println("\t|\t>Payment Successful!!!\t\t\t\t\t|");
					System.out.println("\t|_______________________________________________________________|");
				   		
			   }
		}
		
		
	}
	 private boolean CardNumber(String creditNumber)
	 {

		 if(creditNumber.length()==16)
		 {
			 return true;
		 }
		 else
		 {	
			 return false;
		 }
	 }
	 public void makePayment(String debitCardNumber, double amount) 
		{
			if(!CardNumber(debitCardNumber)) 
			{
				System.err.println("Please enter 16 digit of card number......");
			}
			else
			{
				if(this.validateAmount(amount)) {
					   System.out.println("\t|\tProcessing payment via Debit Card...\t\t\t|");
					   System.out.println("\t|\t>Card Number: "+maskCardNumber(debitCardNumber)+"\t|");
					   System.out.println("\t|\t>Amount Paid RS : "+amount+"\t\t\t|");
					   System.out.println("\t|\t>Payment Successful!!!\t\t\t\t|");
					   System.out.println("\t|_______________________________________________________________|");
					   		
				   }
			}
			
			
		}
		 
	
	 private String maskCardNumber(String cardNumber) 
	 {
		 
		 return "************"+cardNumber.substring(12,16);
	 }
}
