package com.ujjwal_ConstructorScenarioProgram_26feb;

import java.util.Scanner;

public class StudentGradeCalculatorELC
{
	public static void main(String []args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter Student Name: ");
		String name=sc.nextLine();
		System.out.print("Enter Student Marks: ");
		int marks=sc.nextInt();
		Student student= new Student(name,marks);
		StudentGrade cal=CalculateStudentGrade.calculateGrade(student);
		System.out.println(cal);
		sc.close();

	}
}
