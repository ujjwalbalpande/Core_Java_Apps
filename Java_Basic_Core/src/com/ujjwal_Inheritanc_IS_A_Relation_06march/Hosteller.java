package com.ujjwal_Inheritanc_IS_A_Relation_06march;

public class Hosteller extends StudentSchool
{
	 double hostelFee ;

	public Hosteller(int studentId, String name, double examFee, double hostelFee) 
	{
		super(studentId, name, examFee);
		this.hostelFee = hostelFee;
	}
	public double payFee(double amount) 
	{
		return (super.examFee + hostelFee) - amount;//2000+1000 = 3000 / 1000 // 3000 - 3000 // 0 
	}
	
	@Override
	public String toString() {
		return "Hosteller [hostelFee=" + hostelFee + ", studentId=" + studentId + ", name=" + name + ", examFee="
				+ examFee + "]";
	}
	

	 
}
