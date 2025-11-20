package com.ujjwal_object_passing_28feb;

public class Employee 
{
  int id; 
	String name;
	double basicSalary;
	double HRAPer; 
	double DAPer;
	
public Employee(int id, String name, double basicSalary, double hRAPer, double dAPer) 
{
		super();
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
		HRAPer = hRAPer;
		DAPer = dAPer;
	}

public double  calculateGrossSalary() 
{
	  double gross_salary = basicSalary +HRAPer +DAPer;
	  return gross_salary;
}

@Override
public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", basicSalary=" + basicSalary + ", HRAPer=" + HRAPer + ", DAPer="
			+ DAPer + "]";
}

}
