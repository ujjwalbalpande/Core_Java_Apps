package com.ujjwal.MethodOverriding20March;

import java.util.Scanner;

public class EmployeeSalary 
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("\t\t***Salary Calculation Menu***");
		System.out.println("\t\t=============================");
		System.out.println("\t\t1)FullTime Employees");
		System.out.println("\t\t2)PartTime Employees");
		System.out.print("Please select the Employee type : ");
		int choice = Integer.parseInt(sc.nextLine());
		
		switch(choice)
		{
		case 1:
			System.out.print("Enter Fulltime Employee Id : ");
			int id = Integer.parseInt(sc.nextLine());
			System.out.print("Enter Fulltime Employee Name : ");
			String name = sc.nextLine();
			System.out.print(name+ " Salary is :");
			int sal = sc.nextInt();
			
			Employee124 full  = new FullTimeEmployee(id, name, sal);
			double calculateSalary = full.calculateSalary();
			System.out.println("Fulltime salary of "+name+" is :"+calculateSalary);
			break;
		
		case 2:
			System.out.print("Enter PartTime Employee Id : ");
			id = Integer.parseInt(sc.nextLine());
			System.out.print("Enter PartTime Employee Name : ");
			name = sc.nextLine();
			System.out.print("Enter your hourly rate: ");
			double hourlyRate = sc.nextDouble();
			System.out.print("Enter your total works hour in the month : ");
			int hoursWorked	= sc.nextInt();		
			Employee124 part = new PartTimeEmployee(id, name, hourlyRate, hoursWorked);
			calculateSalary = part.calculateSalary();
			System.out.println("PartTime salary of "+name+" is :"+calculateSalary);
			break;
			default :
				System.err.println("Error:You choose Invalid Option");
		}
		sc.close();
	}
		
		
	}


