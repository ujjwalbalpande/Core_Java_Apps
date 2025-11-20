package com.ujjwal_Abstract_class_and_abstract_Methods26march;

public class ScienceStudent extends SchoolStudent 
{
	private int physicsMarks;
	private int chemistryMarks;
	private int mathsMarks;
	
	
	public ScienceStudent(int physicsMarks, int chemistryMarks, int mathsMarks)
	{
		super();
		this.physicsMarks = physicsMarks;
		this.chemistryMarks = chemistryMarks;
		this.mathsMarks = mathsMarks;
	}


	@Override
	public int getPercentage()
	{
		int percentage = (physicsMarks*chemistryMarks*mathsMarks)/3;
		return percentage;
	}

}
