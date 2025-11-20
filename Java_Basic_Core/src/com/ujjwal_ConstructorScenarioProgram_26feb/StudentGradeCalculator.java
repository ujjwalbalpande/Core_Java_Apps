package com.ujjwal_ConstructorScenarioProgram_26feb;

/*import java.util.Scanner;

public class StudentGradeCalculator
{
	public static void main(String []args)
	{
		Scanner sc= new Scanner(System.in);
		String name=sc.nextLine();
		int marks=sc.nextInt();
		Student student= new Student(name,marks);
		StudentGrade cal=CalculateStudentGrade.calculateGrade(student);
		System.out.println(cal);
		sc.close();

	}
}
class Student 
{
	private String name; 
	private int marks;
	
	public Student(String name, int marks)
	{
		super();
		this.name = name;
		this.marks = marks;
	}

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getMarks() {
		return marks;
	}


	public void setMarks(int marks) {
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "" +name;
	}	
}
class StudentGrade
{
	 private Student student ;   
	private char studentGrade;
	
	public StudentGrade(Student student, char studentGrade) 
	{
		super();
		this.student = student;
		this.studentGrade = studentGrade;
	}

	public Student getStudent()
	{
		return student;
	}

	public void setStudent(Student student)
	{
		this.student = student;
	}

	public char getStudentGrade()
	{
		return studentGrade;
	}

	public void setStudentGrade(char studentGrade) 
	{
		this.studentGrade = studentGrade;
	}
	@Override
	public String toString() 
	{
		return "The Student "+student+" has '"+studentGrade+"' Grade"; 
	}
}
class CalculateStudentGrade 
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
	

}*/

