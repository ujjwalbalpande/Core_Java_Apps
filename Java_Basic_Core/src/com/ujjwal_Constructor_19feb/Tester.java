package com.ujjwal_Constructor_19feb;

import java.util.Scanner;
public class Tester
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        	sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextInt();

        BLC scott = new BLC ();
        scott.setEmployeeData(id,name,salary);

        
        if(salary<=0)
        {
            System.out.println("Salary cannot be negative.");
        }
        else if(salary>=60000)
        {
            System.out.println("Employee is a Developer");
        } 
        else if(salary >= 40000 && salary <=60000)
        {
            System.out.println("Employee is a Designer");
        } 
        else if(salary<40000)
        {
            System.out.println("Employee is a Tester");
        } 
        sc.close();
    }

}
class BLC
{
    private int employeeNumber ;
    private String employeeName ;
    private double employeeSalary;

    public void setEmployeeData(int employeeNumber,String employeeName,double employeeSalary)
    {
        this.employeeNumber = employeeNumber;
        this.employeeName = employeeName ;
        this.employeeSalary = employeeSalary;
    }

}