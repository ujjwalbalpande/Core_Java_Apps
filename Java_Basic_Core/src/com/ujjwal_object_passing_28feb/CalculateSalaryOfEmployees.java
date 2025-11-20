package com.ujjwal_object_passing_28feb;

import java.util.Scanner;

public class CalculateSalaryOfEmployees 
{

	public static void main(String[] args) 
	{
		Scanner sc =new Scanner(System.in);
		
		System.out.println("\t\t=: Companies all Employee Gross Salary Calculator :=");
		System.err.println("\t\t=====================================================");
		Employee emp = new Employee(101, "ujjwal",60000,10000,5000);
		TaxUtil tax = new TaxUtil();
		System.out.println("\t\t\t>Gross Salary of Employee : "+tax.calculateTax(emp));
		
		Manager man = new Manager(102, "Ravi",80000,15000,8000,10000);
		TaxUtil tax1 = new TaxUtil();
		System.out.println("\t\t\t>Gross Salary of Manager : "+tax.calculateTax(man));
		
		Sourcing sor = new Sourcing(102,"Scott",100000,20000,15000,12,10,11);
		TaxUtil tax2 = new TaxUtil();
		System.out.println("\t\t\t>Gross Salary Sourcing : "+tax.calculateTax(sor));
		
		Trainer trainer = new Trainer(104,"Martin",50000,10000,5000,13,10);
		TaxUtil tax3 = new TaxUtil();
		System.out.println("\t\t\t>Gross Salary of Trainer : "+tax.calculateTax(trainer));
	
		System.err.println("\t\t=====================================================");
		System.out.println("\t\t\t=: THANK YOU FOR VISITING :=");
		System.err.println("\t\t\t----------------------------");
		sc.close();
		
	}

}
