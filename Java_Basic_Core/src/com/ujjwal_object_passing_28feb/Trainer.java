package com.ujjwal_object_passing_28feb;

public class Trainer 
{
	int id;
	String name;
	double basicSalary;
	double HRAPer;
	double DAPer; 
	int batchCount;
	double perkPerBatch;
	
	public Trainer(int id, String name, double basicSalary, double hRAPer, double dAPer, int batchCount,double perkPerBatch) 
	{
		super();
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
		HRAPer = hRAPer;
		DAPer = dAPer;
		this.batchCount = batchCount;
		this.perkPerBatch = perkPerBatch;
	} 
	 public double  calculateGrossSalary()
	 {
		 double gross_salary = basicSalary +HRAPer +DAPer +(batchCount * perkPerBatch) ;
		 return gross_salary; 
	 }
	@Override
	public String toString() {
		return "Trainer [id=" + id + ", name=" + name + ", basicSalary=" + basicSalary + ", HRAPer=" + HRAPer
				+ ", DAPer=" + DAPer + ", batchCount=" + batchCount + ", perkPerBatch=" + perkPerBatch + "]";
	}	 
	 
}
