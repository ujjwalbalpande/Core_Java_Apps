package com.ujjwal.ELCandBLC_17feb;

public class RoundedSum
{
	public static int RoundedSum(int num1, int num2, int num3)
	{
		
		int result1 = ((num1/10)+((num1%10)/5))*10;
		int result2 = ((num2/10)+((num2%10)/5))*10;
		int result3 = ((num3/10)+((num3%10)/5))*10;
		
		int sum=result1 + result2 + result3;
		
		return sum;
		
		
		
	}

}