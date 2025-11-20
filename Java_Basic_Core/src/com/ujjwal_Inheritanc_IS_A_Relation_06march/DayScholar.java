package com.ujjwal_Inheritanc_IS_A_Relation_06march;

public class DayScholar extends StudentSchool
{
	 protected double scholarFee;
	 
	 public DayScholar(int studentId, String name, double examFee, double scholarFee) 
		{
			super(studentId, name, examFee);
			this.scholarFee = scholarFee;
		}
	public double payFee(double amount) 
	{
		return (super.examFee + scholarFee) - amount;//2000+1000 = 3000 / 1000 // 3000 - 3000 // 0 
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
