package com.ujjwal_Static_Factory_method_20feb;

import java.util.Scanner;

public class Employee1
{
	int id;
	String name;
	double salary; 
	String department;
	public Employee1(int id, String name, double salary, String department)
	{
		
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}
	@Override
	public String toString() 
	{
		return "Employee1 [id=" + id + ", name=" + name + ", salary=" + salary + ", department=" + department + "]";
	}
	
	public int getId() 
	{
		return id;
	}
	public void setId(int id) 
	{
		this.id = id;
	}
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	public double getSalary() 
	{
		return salary;
	}
	public void setSalary(double salary) 
	{
		this.salary = salary;
	}
	public String getDepartment()
	{
		return department;
	}
	public void setDepartment(String department)
	{
		this.department = department;
	}
	public static Employee1 createEmployee() 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the id of Employee : ");
		int id =sc.nextInt();
		
		System.out.print("Enter the Name Employee: ");
		String name =sc.nextLine();
		name =sc.nextLine();
		
		System.out.print("Enter the Salary of Employee : ");
		double salary =sc.nextDouble();
		
		System.out.print("Enter the Department of Employee : ");
		String depart=sc.nextLine();
		depart=sc.nextLine();
		
		Employee1 emp = new Employee1(id,name,salary,depart);
		return emp;
		
	}
	
	
	

}
