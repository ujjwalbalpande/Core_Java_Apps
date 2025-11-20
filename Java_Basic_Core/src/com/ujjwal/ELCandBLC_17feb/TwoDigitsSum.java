package com.ujjwal.ELCandBLC_17feb;

public class TwoDigitsSum 
{
	public static int getSumOfDigits(int number)//34
	{
		int sum = 0;
		while(number != 0) { //34  3 0
			sum += number % 10;//4 3
			number /= 10;//3 0
		}
		return sum;
	}
}
