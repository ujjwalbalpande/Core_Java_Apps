package com.ujjwal.Method_Overloading_19march;

public class EmployeeWorking 
{
	   
	private double hoursWorked;
	private double hourlyRate;       
	private double annualSalary;    
	private double salesAmount;      
	private int commissionRate;

	public EmployeeWorking(double hoursWorked, double hourlyRate) 
	{
		super();
		this.hoursWorked = hoursWorked;
		this.hourlyRate = hourlyRate;
	}
	public EmployeeWorking(double annualSalary)
	{
		super();
		this.annualSalary = annualSalary;
	}
	public EmployeeWorking(double salesAmount, int commissionRate) 
	{
		super();
		this.salesAmount = salesAmount;
		this.commissionRate = commissionRate;
	} 
	public double calculateSalary() 
	{
		double monthlySal = this.hoursWorked * this.hourlyRate;
		return monthlySal;
	}
	public double calculateSalary(double aannualSal) 
	{
		double annualSal = aannualSal/12;
		return annualSal;
	}
	public double calculateSalary(double salesAmount, int commissionRate) 
	{
		
		double commission = salesAmount*commissionRate/100;
		return commission;
	}
	
	
	
}
