package com.ujjwal_OOP_13Feb;

public class EmployeeSalIncrement 
{
	public static void main(String [] args)
	{
		EmployeeSal empsal =new EmployeeSal();
		empsal.setEmployeeData("Scott","Allen",203,20000,4);
		empsal.calculateSalary();
		System.out.println(empsal.displayDetails());
	}

}
