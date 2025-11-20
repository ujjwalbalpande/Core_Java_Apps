package com.ujjwal_OOPS_14feb;

public class Batter
{
	String names; 
	int runs;
	int matches; 
	float batting_avg;
	
	public void batterDetails(String name,int run, int match) 
	{
		names=name; 
		runs=run;
		matches=match;
		
	}
	public void computeBattingAverage() 
	{
		if(runs<0 || matches<0)
		{
			System.err.println("Error: your enter value is zero OR negative.");

		}
		else if(runs<=0 || matches<=0)
		{
			System.err.println("Error: your enter value is zero OR negative.");

		}
		else
		{
			batting_avg=(float)runs/matches;
			System.out.println("Name of player : "+names);
			System.out.println("Total batting Average : "+batting_avg);
		}
		
	}

}
