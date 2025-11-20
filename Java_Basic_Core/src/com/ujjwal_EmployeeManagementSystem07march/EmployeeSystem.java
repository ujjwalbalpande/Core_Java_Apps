package com.ujjwal_EmployeeManagementSystem07march;

import java.util.Scanner;

public class EmployeeSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("=:Enter Dtails:=");
		System.out.println("=================");
		System.out.print("Enter permanent employee Id : ");
		int id = sc.nextInt();
		if (id <= 0) {
			System.err.println("Invalid Employee Id");
			System.exit(0);

		}
		System.out.print("Enter permanent employee Name : ");
		String name = sc.nextLine();
		name=sc.nextLine();
		if (name.isBlank() ||name.isEmpty())
		{
			System.err.println("Employee Name can't be null");
			System.exit(0);
		}
		System.out.print("Enter permanent employee Salary : ");
		double salary = sc.nextInt();

		if (salary <= 0) 
		{
			System.err.println("Salary can't be 0 or negative ");
			System.exit(0);
		}

		PermanentEmployee emp = new PermanentEmployee(id, name, salary);
		System.out.println(emp);
		emp.netSalary();
		System.out.print("Enter Duration: ");
		int duration = sc.nextInt();

		ContractEmployee con = new ContractEmployee(id, name, salary, duration);
		System.out.println(con);

	}

}
