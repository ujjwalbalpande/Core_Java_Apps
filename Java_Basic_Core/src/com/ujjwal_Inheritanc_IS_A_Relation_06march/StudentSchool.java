package com.ujjwal_Inheritanc_IS_A_Relation_06march;

public class StudentSchool
{
	 int studentId ;
	 String name ;
	 double examFee;
	 
	public StudentSchool(int studentId, String name, double examFee)
	{
		super();
		this.studentId = studentId;
		this.name = name;
		this.examFee = examFee;
	}
	 
	public String displayDetails()
	{
		return "Student [studentId=" + studentId + ", name=" + name + ", examFee=" + examFee + "]\n";
	}
	
	public double payFee()
	{
		return examFee;
	}
}
