package com.ujjwal_OOP_11Feb;

public class Employe {

	public static void main(String[] args) {
		EmployeDetail emp =new EmployeDetail();
		
		emp.eId=101;
		emp.eName="Smith";
		emp.eSalary=100000;
		emp.address="Ameerpet";
		
		System.out.println("-:Information of the Employee :-");
		System.out.println("=================================");
		
		emp.EmployeeDetail();
	}

}
