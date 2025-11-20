package com.ujjwal_Abstract_class_and_abstract_Methods26march;

public abstract class SchoolStudent
{
	protected String studentName;
	protected String studentClass;
	public static int totalNoOfStudents;
	
	
	public SchoolStudent() 
	{
		super();
		totalNoOfStudents++;
	}



	public SchoolStudent(String studentName, String studentClass) 
	{
		super();
		this.studentName = studentName;
		this.studentClass = studentClass;
		totalNoOfStudents++;
	}

	public abstract int getPercentage();
	
	public static int getTotalStudents()
	{
		return totalNoOfStudents;
	}
	
	
}
