/*Write a program to input the basic salary of a person. He gets 15% of the basic as HRA, 
 * 15% of the basic as Conveyance allowance and 10% of the basic as Entertainment
 *  allowance. The total salary is calculated by adding Basic + HRA + Conveyance + Entertainment Allowance. 
 *  Calculate and print the total salary of person Take the Basic Salary from Command Line Argument
*/
package com.ujjwal_Day01_30Jan;

public class Salary
{
	public static void main(String[] args)
	{
		double basicSalary=Double.parseDouble(args[0]);
		
		double hra=(double)15/100*basicSalary;
		
		double conveyance =(double)15/100*basicSalary;
		
		double entertainment =(double)10/100*basicSalary;
		
		double totalSalary=basicSalary+hra+conveyance+entertainment;
		
		System.out.println("Total Salary = "+totalSalary);
		
	}
}
