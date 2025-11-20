package com.ujjwal_EmployeeManagementSystem07march;

public class PermanentEmployee extends EmployeeCal 
{
	protected double providentfund;

	public PermanentEmployee(int employeeId, String employeeName, double employeeSalary)
	{
		super(employeeId, employeeName, employeeSalary);
		providentfund = employeeSalary*0.12;
	}

	@Override
	public String toString() {
		return "PermanentEmployee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", employeeSalary="
				+ employeeSalary + ", providentfund=" + providentfund + "]";
	}
	
	public void netSalary()
	{
		double total_Sal=this.employeeSalary + this.providentfund ;
	}
	
}
