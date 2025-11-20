package com.ujjwal.MethodOverriding20March;

public class FullTimeEmployee extends Employee124
{
	 protected double salary;

	public FullTimeEmployee(int id, String name, double salary)
	{
		super(id, name);
		if(salary<=0) 
		{
			System.err.println("Error: Salary can't be negative!!! ");
			System.exit(0);
		}
		else
		{
			this.salary = salary;
		}
	}
	@Override
	public double calculateSalary()
	{
		
		return salary;
		
	}
	 
}
