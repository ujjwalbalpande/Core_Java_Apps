package com.ujjwal.Method_Overloading_19march;

public class SalaryTester {

	public static void main(String[] args)
	{
		EmployeeWorking emp = new EmployeeWorking(30000);
		EmployeeWorking emp1 = new EmployeeWorking(60000);
		EmployeeWorking emp2 = new EmployeeWorking(50000, 0.10);
		 double s1 = emp2.calculateSalary();
		 double s2 =emp1.calculateSalary(60000);
		 double s3 =emp.calculateSalary(50000, 10);
		 System.out.println("Monthly salary of hourly employee: "+s1);
		 System.out.println("Monthly salary of salaried employee: "+s2);
		 System.out.println("Commission of employee: "+s3);
		
		
	}

}

