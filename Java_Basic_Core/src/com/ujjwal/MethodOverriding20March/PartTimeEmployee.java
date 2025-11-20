package com.ujjwal.MethodOverriding20March;

public class PartTimeEmployee extends Employee124 
{
	  protected double hourlyRate; 
	  protected int hoursWorked;
	  
	public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked)
	{
		super(id, name);
		if(hourlyRate<=0)
		{
			System.err.println("Error :Employee hourly rate can't be zero OR Negative ");
			System.exit(0);
		}
		else
		{
			this.hourlyRate = hourlyRate;
		}
		if(hoursWorked<=0)
		{
			System.err.println("Error: Employee hours of work can't be Negative");
		}
		else
		{
			this.hoursWorked = hoursWorked;
		}
		
	}  
	@Override
	public double  calculateSalary()
	{
		return hourlyRate * hoursWorked;
	}
	  
	  

}
