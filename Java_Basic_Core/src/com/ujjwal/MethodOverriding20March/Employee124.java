package com.ujjwal.MethodOverriding20March;

public class Employee124 
{
	protected int id ;
	protected String name;
	
	public Employee124(int id, String name)
	{
		super();
		if(id<=0)
		{
			System.err.println("Error :Invalid id number it must be possitive.");
			System.exit(0);
			
		}
		else
		{
			this.id = id;
		}
		
		this.name = name;
	}
	public double calculateSalary()
	{
		return 0.0 ;
	}
}
