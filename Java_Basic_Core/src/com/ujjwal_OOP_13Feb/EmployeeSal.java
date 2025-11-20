package com.ujjwal_OOP_13Feb;

public class EmployeeSal 
{
	String firstName;
	String lastName;
	int employeeId;
	double salary;
	int noOfProject;
	
	public void setEmployeeData(String fname,String lname,int id,double sal, int project)
	{
		firstName = fname;
		lastName = lname;
		employeeId = id;
		salary = sal;
		noOfProject = project;
	}
	public void calculateSalary() 
	{
		if(noOfProject>5 && noOfProject<10)
		{
			salary = salary + 5000;
		}
		if(noOfProject>=5 && noOfProject<10)
		{
			salary = salary + 5000;
		}
		else if(noOfProject>=10 && noOfProject<=20)
		{
			salary = salary + 10000;
		}
		else if(salary>20)
		{
			salary = salary + 15000;
		}
		else 
		{
		System.out.println("No Increment and salary remane :"+salary);	
		}
	}
	public String displayDetails()
	{
		return "[ The Employee :"+firstName+" "+lastName+" || id is : " +employeeId+" || and Total number of project is : "+noOfProject+" || and according to number of project he get Total Salary : "+salary+" ]";
	}
}
