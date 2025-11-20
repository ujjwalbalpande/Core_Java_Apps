package com.ujjwal.ELCandBLC_17feb;

public class TwoDigitsDifference 
{
	public static int getDiffOfDigits(int number)
	{		
		int lastDigit=number%10;
		int firstDigit=number/10;
		
		int sub = firstDigit - lastDigit;
		
		return sub;
		
	}

}
