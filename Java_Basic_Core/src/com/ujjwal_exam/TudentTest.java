package com.ujjwal_exam;

public class TudentTest {

	public static void main(String[] args) 
	{
		System.out.println("Science Student Details:");
		SceinceStudent scienceStudent = new SceinceStudent("Anjali", 101, 85, 90, 80);
		System.out.println(scienceStudent);
		System.out.println("Percentage:"+scienceStudent.calculatePercentage()+"%");
		System.out.println(" Arts Student Details:");
		ArtsStudent artsStudent = new ArtsStudent("Aryan", 102, 75, 80, 85);
		System.out.println(artsStudent);
		System.out.println("Percentage:"+artsStudent.calculatePercentage()+"%");
		

	}

}
class Student
{
	protected String name ;
	protected int rollNumber;
	public Student(String name, int rollNumber)
	{
		super();
		this.name = name;
		this.rollNumber = rollNumber;
	}
	
	@Override
	public String toString() {
		return "Student [name=" + name + ", rollNumber=" + rollNumber + "]";
	}

	public double calculatePercentage()
	{
		return 0.0;
	}
}
class SceinceStudent extends Student
{
	private int physicsMarks;
	private int chemistryMarks;
	private int mathMarks;
	public SceinceStudent(String name, int rollNumber, int physicsMarks, int chemistryMarks, int mathMarks) {
		super(name, rollNumber);
		this.physicsMarks = physicsMarks;
		this.chemistryMarks = chemistryMarks;
		this.mathMarks = mathMarks;
	}

	public double calculatePercentage()
	{
		double percent = ((this.physicsMarks + chemistryMarks+ this.mathMarks)/3);
		return percent;
		
	}

	@Override
	public String toString() {
		return "SceinceStudent [name=" + name + ", rollNumber=" + rollNumber + ", physicsMarks=" + physicsMarks
				+ ", chemistryMarks=" + chemistryMarks + ", mathMarks=" + mathMarks + "]\n";
	}
	
	
}
class ArtsStudent extends Student
{
	private int historyMarks;
	private int geographyMarks;
	private int englishMarks;
	public ArtsStudent(String name, int rollNumber, int historyMarks, int geographyMarks, int englishMarks) 
	{
		super(name, rollNumber);
		this.historyMarks = historyMarks;
		this.geographyMarks = geographyMarks;
		this.englishMarks = englishMarks;
	}
	public double calculatePercentage()
	{
		double percent = ((this.historyMarks+ this.geographyMarks+ this.englishMarks)/3);
		return percent;
		
	}
	@Override
	public String toString() {
		return "ArtsStudent [name=" + name + ", rollNumber=" + rollNumber + ", historyMarks=" + historyMarks
				+ ", geographyMarks=" + geographyMarks + ", englishMarks=" + englishMarks + "]";
	}
	
	

}