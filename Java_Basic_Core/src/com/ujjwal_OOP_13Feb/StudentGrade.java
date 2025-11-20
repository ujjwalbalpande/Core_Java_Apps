package com.ujjwal_OOP_13Feb;

public class StudentGrade 
{

	int studentId;
	String studentName;
	int marks; 
	char grade;
	
	 public void setStudentData(int id ,String name ,int mark)
	 {
		 studentId = id;
		 studentName = name;
		 marks = mark;
	 }
	 public void calculateGrade()
	 {
		 if(marks>90)
		 {
			 grade = 'A';
		 }
		 else if(marks>=81 && marks<=90)
		 {
			 grade = 'B';
		 }
		 else if(marks>=71 && marks<=80)
		 {
			 grade = 'C';
		 }
		 else if(marks>=61 && marks<=70)
		 {
			 grade = 'D';
		 }
		 else
		 {
			 grade = 'E';
		 }
	 }
	 public String getStudentData()
	 {
		 return "[ The Id of student : "+studentId+" || Student Name : "+studentName+" ||Student marks : "+marks+ " || and Grade is : "+grade+"]";	
	 }

}
