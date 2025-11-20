package com.ujjwal_object_passing_28feb;

public class TaxUtil
{
	
	public double calculateTax(Employee employee)
	{
		double sal = employee.calculateGrossSalary();
		double tax = 0.0;
		if(sal>30000)
		{
			tax = sal*0.2;
		}
		else 
		{
			tax = sal*0.05;
		}
		return tax;
	}
		

	public double calculateTax(Manager manager)
	{
		double sal = manager.calculateGrossSalary();
		double tax = 0.0;
		if(sal>30000)
		{
			tax = sal*0.2;
		}
		else 
		{
			tax = sal*0.05;
		
		}
		return tax;
	}
	public double calculateTax(Trainer trainer)
	{
		double sal = trainer.calculateGrossSalary();
		double tax = 0.0;
		if(sal>30000)
		{
			tax = sal*0.2;
		}
		else 
		{
			tax = sal*0.05;
		
		}
		return tax;
	}
	public double calculateTax(Sourcing sourcing)
	{
		double sal = sourcing.calculateGrossSalary();
		double tax = 0.0;
		if(sal>30000)
		{
			tax = sal*0.2;
		}
		else 
		{
			tax = sal*0.05;
		
		}
		return tax;
	}
}
