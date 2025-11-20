package com.ujjwal_OOPS_14feb;

public class BowlerCalculate
{
	public static void main(String[] args)
	{
		Bowler ball =new Bowler();
		ball.bowlerDetails("virat", 10, 10,270, 463);
		ball.computeBowlingAverage();
		
		System.out.println("============================================================");
		
		ball.computeStrikeRate();
		
		System.out.println("============================================================");
		
		ball.showStatistics();
	}

}
