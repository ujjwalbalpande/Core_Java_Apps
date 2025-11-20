package com.ujjwal_Constructor_19feb;

import java.util.*;
public class EmployeeTesterELC
{
     public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        String first = sc.nextLine();
        String last = sc.nextLine();
        int id = sc.nextInt();
        double salary = sc.nextDouble();
        int project = sc.nextInt();

	if(salary < 0 )
	{
		System.out.println("Salary cannot be negative");
	}
	else if(project < 0)
	{
		System.out.println("Number of projects cannot be negative");
	}
	else
	{
		BLCclass smith = new BLCclass();
       	smith.setEmployeeData(first,last,id,salary,project);
		smith.calculateSalary();
		smith.getEmployeeDetail();
	}


	sc.close();
    }

} 
class BLCclass
{
    private String firstName;   
    private String lastName;
    private int employeeId; 
    private double salary;  
    private int NoOfProject;

    public void setEmployeeData(String firstName , String lastName , int employeeId , double salary ,int NoOfProject)
    {
        
        this.firstName = firstName;   
        this.lastName = lastName;
        this.employeeId = employeeId; 
        this.salary = salary;  
        this.NoOfProject = NoOfProject;
    } 
public void calculateSalary(){

if(NoOfProject>5 && NoOfProject<10)
	{
	salary=salary+5000;
	}
	else if(NoOfProject>=10 && NoOfProject<20)
	{
	salary=salary+10000;
	}
	else if(NoOfProject>20)
	{
	salary=salary+12000;
	}


}
    public void getEmployeeDetail()
    {
        System.out.println("Employee Details:");
        System.out.println("Name:"+ firstName+" " + lastName);
        System.out.println("Employee ID:" +employeeId);
        System.out.println("Updated Salary:"+this.salary);
    }



}
