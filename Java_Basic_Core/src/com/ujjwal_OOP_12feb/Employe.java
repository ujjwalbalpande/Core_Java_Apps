package com.ujjwal_OOP_12feb;
import java.util.*;

public class Employe
{
	int employeeId;
	String employeeName;
	double employeeSalary;
	
	public void setEmployeeData()
	{
		
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter the Employe Id : ");
		employeeId = sc.nextInt();
		System.out.print("Enter the Employe Name : ");
		employeeName = sc.nextLine();
		employeeName = sc.nextLine();
		System.out.print("Enter the Employe Salary : ");
		employeeSalary = sc.nextDouble();
		sc.close();
	}
	public void getEmployeeData()
	{
		System.out.println("----------------------------------");
		System.out.println("The Employe Id is : "+employeeId);
		System.out.println("The Name Employe is : "+employeeName);
		System.out.println("The Price Employe is : "+employeeSalary);
	}
}
