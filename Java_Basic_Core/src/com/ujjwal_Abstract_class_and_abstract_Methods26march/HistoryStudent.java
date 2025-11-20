package com.ujjwal_Abstract_class_and_abstract_Methods26march;

public class HistoryStudent extends SchoolStudent 
{

	private int historymarks;
	private int civicsMarks;
	
	public HistoryStudent(int historymarks, int civicsMarks) 
	{
		super();
		this.historymarks = historymarks;
		this.civicsMarks = civicsMarks;
	}

	@Override
	public int getPercentage() 
	{
		int percentage = (historymarks * civicsMarks)/2;
		return percentage;
	}

}
