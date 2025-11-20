package Stream_ApI_day1;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Tester
{
	private static final String RED = "\033[1;31m"; // RED
	private static final String RESET = "\u001B[0m"; // Text Reset
	private static final String GREEN = "\033[1;32m"; // GREEN
	public static void main(String[] args) 
	{
		List<Employee> list = EmployeeAdder.addDetails();
		Set<Integer> set = new HashSet<>();
		Set<String> set2 = new HashSet<>();
		System.out.println(GREEN+"========================================================================================"+RESET);
		System.out.println(RED+"\t\t\t\t\tQuestion 1 to 25 solutions"+RESET);
		System.out.println(GREEN+"========================================================================================"+RESET);


//		 1. Filter Employees by Gender:
//		 - Retrieve a list of all female employees.
		System.out.println(RED+"*****Retrieve a list of all female employees********"+RESET);
		
		list.stream().filter(str ->str.getGender().equals("Female")).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);

		System.out.println(RED+"*****Get a list of employees older than 30 years.********"+RESET);
//		2. Filter Employees by Age:
//			   - Get a list of employees older than 30 years.
		list.stream().filter(num->num.getAge()>30).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
		System.out.println(RED+"*****Find employees with a salary greater than $50,000.********"+RESET);
//		3. Filter Employees by Salary:
//			   - Find employees with a salary greater than $50,000.
		list.stream().filter(num ->num.getSalary()>50000).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		4. Map Employee Names:
//		   - Create a list of employee names (Strings).
		System.out.println(RED+"*************Create a list of employee names (Strings)*************"+RESET);
		List<String> list2 = list.stream().map(str->str.getName()).toList();
		System.out.println("List of All Employees : "+list2);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		5. Calculate Average Salary:
//		   - Calculate the average salary of all employees.
		System.out.println(RED+"*********Calculate the average salary of all employees.*******"+RESET);
		Double collect = list.stream().collect(Collectors.averagingDouble(Employee::getSalary));
		System.out.println("List of All EMployees :"+collect);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		6. Find Maximum Salary:
//	   - Find the employee with the highest salary.
		System.out.println(RED+"*********Find the employee with the highest salary.********"+RESET);
		double maxSal = list.stream().mapToDouble(Employee::getSalary).max().orElseThrow();
		System.out.println("Maximum Salary of Employee : "+maxSal);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		7.Group Employees by Gender:
//		- Group employees by gender and return
//	   	a map with gender as the key and a list of employees as the value.
		System.out.println(RED+"******Group employees by gender and return a map******"+RESET);
		list.stream().collect(Collectors.groupingBy(Employee::getGender)).forEach((p1,p2)->System.out.println(p1+" : "+p2));
		System.out.println(GREEN+"========================================================================================"+RESET);
//		8. Count Male Employees:
//		- Count the number of male employees.
		System.out.println(RED+"**********Count the number of male employees.*********"+RESET);
		long count = list.stream().filter(str->str.getGender().equals("Male")).count();
		System.out.println("Total Number of Male Employee : "+count);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		9. Sum of All Salaries:
//		- Calculate the total sum of salaries for all employees.
		System.out.println(RED+"*********Calculate the total sum of salaries for all employees.**********"+RESET);
		DoubleSummaryStatistics collect2 = list.stream().collect(Collectors.summarizingDouble(Employee::getSalary));
		double sum = list.stream().mapToDouble(x->x.getSalary()).sum();
		System.out.println("Total Sum of all Employee Salary m1: "+collect2.getSum());
		System.out.println("Total Sum of all Employee Salary m2: "+sum);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		10. Sort Employees by Name:
//	    - Sort the employees by their names in alphabetical order.
		System.out.println(RED+"*******Sort the employees by their names in alphabetical order.*****"+RESET);
		list.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		11. Sort Employees by Age:
//	    - Sort the employees by age in ascending order.
		System.out.println(RED+"**********Sort the employees by age in ascending order.********"+RESET);
		List<Employee> list3 = list.stream().sorted((p1,p2)->p1.getAge()-p2.getAge()).toList();

		System.out.println("the employees age in ascending order : "+list3);
		System.out.println("====================================================================================================================");

		list.stream().sorted(Comparator.comparing(Employee::getAge)).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		12. Sort Employees by Salary:
//	    - Sort the employees by salary in descending order.
		System.out.println(RED+"*********Sort the employees by salary in descending order.******"+RESET);
		list.stream().sorted(Comparator.comparing(Employee::getAge).reversed()).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		13. Find Oldest Employee:
//	    - Find the oldest employee.
		System.out.println(RED+"*********Find the oldest employee.*********"+RESET);
		int orElseThrow = list.stream().mapToInt(Employee::getAge).max().orElseThrow();
		System.out.println(orElseThrow);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		14. Group Employees by Age:
//	    - Group employees into age groups (e.g., 20-30, 31-40, etc.)
//	    and return a map with age group as the key and a list of employees as the value.
		System.out.println(RED+"****Group employees into age groups (e.g., 20-30, 31-40, etc.)*****"+RESET);
		list.stream().collect(Collectors.groupingBy((t) ->
					{int age = t.getAge();
						if(age>=20 && age<=30)
							return "20-30";
						else if (age>=31 && age<=40)
							return "31-40";
						else
							return "40+";
					})).forEach((key,value)->System.out.println(key+ " - "+value ));

		System.out.println(GREEN+"========================================================================================"+RESET);
//		15. Find Employees with a Specific Age:
//	    - Find all employees who are exactly 35 years old.
		System.out.println(RED+"************ Find all employees who are exactly 35 years old.***********"+RESET);
		list.stream().filter(k->k.getAge()==35).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);

//		16. Calculate the Sum of Salaries by Gender:
//	    - Calculate the sum of salaries for each gender (i.e., male and female)
//	    and return a map with gender as the key and the sum of salaries as the value.
		System.out.println(RED+"********* Calculate the sum of salaries for each gender**********"+RESET);
		list.stream()
		.collect(Collectors.groupingBy(Employee::getGender ,
				Collectors.summingDouble(Employee::getSalary)))
		.forEach((key,value)->System.out.println(key +" - "+value));
		System.out.println(GREEN+"========================================================================================"+RESET);
	
	
//		17. Find Employees with Names Starting with "J":
//	    - Find all employees whose names start with the letter "E."
		System.out.println(RED+"*********Find all employees whose names start with the letter J******"+RESET);
		list.stream().filter(k->k.getName().startsWith("E")).forEach(System.out::println);
	
//		18. Calculate the Average Salary for Male and Female Employees:
//	    - Calculate the average salary separately for male
//	    and female employees and return a map with gender
//	    		as the key and the average salary as the value.
		System.out.println(RED+"**********Calculate the average salary separately for male and female*********"+RESET);
		list.stream()
		.collect(Collectors.groupingBy(Employee::getGender,
				Collectors.averagingDouble(Employee::getSalary)))
		.forEach((key,value)->System.out.println(key+" - "+value));
		System.out.println(GREEN+"========================================================================================"+RESET);
	
//		19. Find the Top N Highest Paid Employees:
//	    - Find the top N employees with the highest salaries.
	
		System.out.println(RED+"*******Find the top N employees with the highest salaries.********"+RESET);
		list.stream().sorted((p1, p2) -> -(int)(p1.getSalary()-p2.getSalary()))
		.limit(5).forEach(System.out::println);
	
		list.stream()
		.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
		.limit(3)
		.forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
	
//		20. Retrieve Distinct Age Values:
//	    - Get a list of distinct ages of all employees.
		System.out.println(RED+"*********Get a list of distinct ages of all employees.*********"+RESET);
	
		list.stream().filter(key->!set.add(key.getAge())).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		21. Find the Three Lowest-Paid Employees:
//	   - Find and display the names of the three employees with the lowest salaries.
		System.out.println(RED+"*******Find and display the names of the three employees with the lowest salaries.********"+RESET);
//		list.stream().map(num->num.getSalary()).sorted((p1,p2)->)
		list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).map(Employee::getName).limit(3).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		22. Sort Employees by Name Length:
//		   - Sort employees by the length of their names (shortest to longest).
		System.out.println(RED+"***********Sort employees by the length of their names (shortest to longest).*******"+RESET);
		list.stream().sorted((p1,p2)->p1.getName().length()- p2.getName().length()).forEach(System.out::println);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		23. Group Employees by Age Range:
//		- Group employees into custom
//	   	age ranges (e.g., 20-29, 30-39, etc.) and
//	   	return a map with the age range as the key and a list of employees as the value.
		System.out.println(RED+"*********Group employees into custom age ranges (e.g., 20-29, 30-39, etc.)*********"+RESET);
		list.stream().collect(Collectors.groupingBy(p->{int age=p.getAge();
	                                                        if(age>20 && age<=29)
	                                                        {
	                                                        	return "20-29";
	                                                        }
	                                                        else if(age>=30 && age<=39)
	                                                        {
	                                                        	return "30-39";
	                                                        }
															return "40";
		                                             })).forEach((k,v)->System.out.println(k+" - "+v));
		System.out.println(GREEN+"========================================================================================"+RESET);
//		24. Find the Average Salary of Employees Aged 30 or Younger:
//		- Calculate the average salary of employees aged 30 or younger.

		System.out.println(RED+"********Calculate the average salary of employees aged 30 or younger.******"+RESET);
		double avgSal = list.stream().filter(num->num.getAge()<=30).mapToDouble(num->num.getSalary()).average().orElseThrow();
		System.out.println("Average Salary of Employee below 30 : "+avgSal);
		System.out.println(GREEN+"========================================================================================"+RESET);
//		25. Find the Names of Male Employees with Salaries Over $60,000:
//		   - Retrieve the names of male employees with salaries over $60,000.
		System.out.println(RED+"**********Retrieve the names of male employees with salaries over $53,000.***********"+RESET);
		List<String> list4 = list.stream().filter(num->num.getSalary()>=53000 && num.getGender().equals("Male")).map(str->str.getName()).toList();
		System.out.println("Male Employees with Salaries Over $60,000 : "+list4);
		System.out.println(GREEN+"========================================================================================"+RESET);
		System.out.println(RED+"=============================================END========================================"+RESET);
		System.out.println(GREEN+"========================================================================================"+RESET);

	}

}
