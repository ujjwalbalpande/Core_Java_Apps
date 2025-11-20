package com.ujjwal_OOP_13Feb;

public class StudentGradeDetail
{
	public static void main(String[] args)
	{
		StudentGrade student =new StudentGrade();
		student.setStudentData(101,"smith", 82);
		student.calculateGrade();
		
		System.out.println(student.getStudentData());

	}

}
