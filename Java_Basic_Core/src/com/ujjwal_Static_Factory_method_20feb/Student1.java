package com.ujjwal_Static_Factory_method_20feb;
import java.util.*;
public class Student1
{
	private String name ;
	private int age ;
	private String grade ;
	
	public Student1(String name, int age, String grade)
	{
		
		this.name = name;
		this.age = age;
		this.grade = grade;
	}

	@Override
	public String toString()
	{
		return "Student1 [name=" + name + ", age=" + age + ", grade=" + grade + "]";
	}

	public String getName() 
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public int getAge() 
	{
		return age;
	}

	public void setAge(int age)
	{
		this.age = age;
	}

	public String getGrade() 
	{
		return grade;
	}

	public void setGrade(String grade) 
	{
		this.grade = grade;
	}
	
	public static Student1 createStudent()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the name of Student : ");
		String name = sc.nextLine();
		System.out.print("Enter the Age of Student : ");
		int age = sc.nextInt();
		System.out.print("Enter the Grade of Student");
		String grade = sc.nextLine();
		grade = sc.nextLine();
		
		Student1 std = new Student1(name,age,grade);
		return std;
		
		
	}
	

}
