package com.ujjwal_Constructor_Overloading_27feb;

public class Sports
{
	private String sportName;
	private int teamSize;
	private String sportType;
	
	public Sports()
	{
		super();
	
	}

	public Sports(String sportName, int teamSize)
	{
		
		super();
		this.sportName = sportName;
		this.teamSize = teamSize;
		this.sportType="Unknown";
	}

	public Sports(String sportName, int teamSize, String sportType)
	{
		super();
		this.sportName = sportName;
		if(teamSize<=0)
		{
			System.err.println("Error:Team size must be positive. ");
		}
		else
		{
			this.teamSize = teamSize;
		}
		
		this.sportType = sportType;
	}
	public void displayInfo()
	{
		System.out.println("\t\t>The Sport Name : "+this.sportName);
		System.out.println("\t\t>Total number of players : "+this.teamSize);
		System.out.println("\t\t>The Sport Name : "+this.sportType);
	}
	
	
}
