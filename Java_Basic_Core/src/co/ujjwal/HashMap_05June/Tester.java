package co.ujjwal.HashMap_05June;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Tester
{
	public static void main(String[] args)
	{
		Map<Student,Integer> student= new HashMap<>();
		student.put(new Student(101, "Scott",23), 1);
		student.put(new Student(102, "Alen",22), 2);
		student.put(new Student(103, "Smith",21), 3);
		student.put(new Student(104, "Scott",24), 4);
		student.forEach((k,v)-> System.out.println(k+" : "+v));
		
	}
}

record Student(int id , String name, int age ) 
{

	@Override
	public int hashCode() {
		return id;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && id == other.id && Objects.equals(name, other.name);
	}
	
	

	
}
