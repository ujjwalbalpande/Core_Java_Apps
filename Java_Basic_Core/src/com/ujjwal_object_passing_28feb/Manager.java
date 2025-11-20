package com.ujjwal_object_passing_28feb;

public class Manager
{
	int id;
	String name;
	double basicSalary;
	double HRAPer;
	double DAPer; 
	double projectAllowance;
	 
	public Manager(int id, String name, double basicSalary, double hRAPer, double dAPer, double projectAllowance) 
	{
		super();
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
		HRAPer = hRAPer;
		DAPer = dAPer;
		this.projectAllowance = projectAllowance;
	}
	public double calculateGrossSalary() 
	{
		double gross_salary = basicSalary +HRAPer +DAPer + projectAllowance;
		return gross_salary;
	}
	@Override
	public String toString() {
		return "Manager [id=" + id + ", name=" + name + ", basicSalary=" + basicSalary + ", HRAPer=" + HRAPer
				+ ", DAPer=" + DAPer + ", projectAllowance=" + projectAllowance + "]";
	}
	
	 
	 
}
