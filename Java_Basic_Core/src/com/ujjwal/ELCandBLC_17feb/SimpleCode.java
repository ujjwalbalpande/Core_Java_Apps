package com.ujjwal.ELCandBLC_17feb;

import java.util.*;
public class SimpleCode
{
    public static void main(String []args)
	{
	    Scanner sc =new Scanner(System.in);
	    int num =sc.nextInt();
		if(num ==0)
		{
		    System.out.println("Zero Not Allowed");
		}
		else if(num < 0)
		{
		    System.out.println("Negative value Not Allowed");
		}
        else System.out.println(NextMultipleOfHundredNew.getNextMultipleOfHundred(num));
		sc.close();
	}
}

class NextMultipleOfHundredNew
{
    public static int getNextMultipleOfHundred(int number)
 {   
        return (number / 100+1)*100;
}

}
