package com.ujjwal.ELCandBLC_17feb;

public class NextMultipleOfHundred 
{
 public static int getNextMultipleOfHundred(int number)
 {
	int next= (number / 100)+1;
	next *= 100; 
	
	return next;
	 
 }
}
