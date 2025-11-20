package com.ujjwal_OOPS_14feb;

public class Bowler
{
	String bowlerName;
	int wickets;
	int matches;
	int balls_bowled;
	int runs_conceded;
	
	public void bowlerDetails(String name, int wicket, int match, int balls, int runs)
	{
		bowlerName = name;
		wickets = wicket;
		matches = match;
		balls_bowled = balls;
		runs_conceded = runs;
		
	}
	public void computeBowlingAverage()
	{
		
		if(runs_conceded<0 || wickets<0 || matches<0 || balls_bowled<0)
		{
			System.err.println("Error: your enter value is zero OR negative.");
		}
		else if(runs_conceded<=0 || wickets<=0 ||balls_bowled<=0)
		{
			System.err.println("Error: your enter value is zero OR negative.");
		}
		else
		{
			double bowling_avg = (double)runs_conceded / wickets;
			System.out.println("Bowler Name : "+bowlerName);
			System.out.println("Bowling Average : "+bowling_avg);
			
		}
	}
	public void computeStrikeRate()
	{
		if(runs_conceded<0 || matches<0 || balls_bowled<0 || runs_conceded<0)
		{
			System.err.println("Error: your enter value is zero OR negative.");
		}
		else if(runs_conceded<=0 ||balls_bowled<=0)
		{
			System.err.println("Error: your enter value is zero OR negative.");
		}
		else
		{
			double strike_rate = (double)runs_conceded / balls_bowled;
			System.out.println("Bowler Name : "+bowlerName);
			System.out.println("Bowling Average : "+strike_rate);
		}
		
	}
	public void showStatistics()
	{
		if(runs_conceded<0 || matches<0 || balls_bowled<0 || runs_conceded<0)
		{
			System.err.println("Error: your enter value is zero OR negative.");
		}
		else if(runs_conceded<=0 ||balls_bowled<=0)
		{
			System.err.println("Error: your enter value is zero OR negative.");
		}
		else
		{
			System.out.println("\t\tStatistics\t\t");
			System.out.println("\t\t----------\t\t");
			System.out.println("Bowler name : "+bowlerName);
			System.out.println("Wickets : "+wickets);
			System.out.println("Total number of matches : "+matches);
			System.out.println("Balls Bowled : "+balls_bowled);
			System.out.println("Runs Conceded: "+runs_conceded);
		}
		
	}
}
