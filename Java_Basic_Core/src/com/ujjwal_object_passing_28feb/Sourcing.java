package com.ujjwal_object_passing_28feb;

public class Sourcing 
{
	 int id; 
	 String name; 
	 double basicSalary;
	 double HRAPer;
	 double DAPer; 
	 int enrollmentTarget;
	 int enrollmentReached;
	 double perkPerEnrollment;
	 
	public Sourcing(int id, String name, double basicSalary, double hRAPer, double dAPer, int enrollmentTarget,int enrollmentReached, double perkPerEnrollment)
	{
		super();
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
		HRAPer = hRAPer;
		DAPer = dAPer;
		this.enrollmentTarget = enrollmentTarget;
		this.enrollmentReached = enrollmentReached;
		this.perkPerEnrollment = perkPerEnrollment;
	}
	public double calculateGrossSalary() 
	{
		double gross_salary = basicSalary +HRAPer +DAPer +((enrollmentReached/enrollmentTarget)*100)*perkPerEnrollment;
		
		return gross_salary;
		
	}
	@Override
	public String toString() {
		return "Sourcing [id=" + id + ", name=" + name + ", basicSalary=" + basicSalary + ", HRAPer=" + HRAPer
				+ ", DAPer=" + DAPer + ", enrollmentTarget=" + enrollmentTarget + ", enrollmentReached="
				+ enrollmentReached + ", perkPerEnrollment=" + perkPerEnrollment + "]";
	}

	 
}
