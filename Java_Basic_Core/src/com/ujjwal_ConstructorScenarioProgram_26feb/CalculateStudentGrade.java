package com.ujjwal_ConstructorScenarioProgram_26feb;

public class CalculateStudentGrade 
{
	public static StudentGrade calculateGrade(Student stu)
	{
		char grade;
		int marks= stu.getMarks();
		if(marks>90 )
		{
			grade='A';

		}
		else if(marks>=75)
		{
			grade='B';

		}
		else if(marks>= 60)
		{
			grade='C';

		}
		else if(marks< 60 )
		{
			grade='D';

		}else {
			grade='f';
		}
		                          
		 return new StudentGrade(stu,grade);
	}
	

}
