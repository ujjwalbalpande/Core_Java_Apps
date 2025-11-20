package Stream_ApI_day1;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Tester2 {
	private static final String RED = "\033[1;31m"; // RED
	private static final String RESET = "\u001B[0m"; // Text Reset
	private static final String GREEN = "\033[1;32m"; // GREEN
	private static final String YELLOW = "\033[1;33m"; // YELLOW

	public static void main(String[] args) {

		List<Employee> list = EmployeeAdder.addDetails();
		Set<Integer> set = new HashSet<>();
		Set<String> set2 = new HashSet<>();
		System.out.println(GREEN+ "========================================================================================" + RESET);
		System.out.println(RED + "\t\t\t\t\tQuestion 26 to 50 solutions" + RESET);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			26. Find the Youngest Female Employee:
//			   - Find the youngest female employee.
		System.out.println(RED + "**********Find the youngest female employee.**********" + RESET);
		Employee employee = list.stream().filter(str -> str.getGender().equals("Female"))
				.collect(Collectors.minBy((p1, p2) -> p1.getAge() - p2.getAge())).get();
		System.out.println(employee);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			27. Retrieve the Names of Employees in Reverse Order:
//			   - Get a list of employee names in reverse order (from the last employee to the first).
		System.out.println(RED + "******Get a list of employee names in reverse order*******" + RESET);
		List<String> collect = list.stream().map(str -> str.getName()).collect(Collectors.toList());
		Collections.reverse(collect);
		System.out.println(collect);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			28. Find the Highest Salary Among Female Employees:
//			   - Find the highest salary among female employees.
		System.out.println(RED + "******Find the highest salary among female employees." + RESET);
		Employee employee3 = list.stream().filter(k -> k.getGender().equals("Female"))
				.collect(Collectors.maxBy((p1, p2) -> (int) (p1.getSalary() - p2.getSalary()))).get();
		System.out.println(employee3);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			29. Group Employees by Age and Gender:
//			   - Group employees by both age and gender and return a multi-level map.
		System.out.println(
				RED + "********Group employees by both age and gender and return a multi-level map.*****" + RESET);
		Map<String, List<Employee>> collect2 = list.stream().collect(Collectors.groupingBy(Employee::getGender));
		collect2.forEach((x, y) -> {
			System.out.println(x + " : ");
			y.stream().collect(Collectors.groupingBy(Employee::getAge)).forEach((k, l) -> {
				System.out.println(k + " :");
				System.out.println(l);
			});

		});
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			30. Find the Sum of Salaries for Employees with Names Containing "Smith":
//			- Calculate the sum of salaries for employees whose names contain the substring "Smith."
		System.out.println(
				RED + "******* Calculate the sum of salaries for employees whose names contain the substring Smith***"
						+ RESET);
		double sum = list.stream().filter(str -> str.getName().contains("Smith")).mapToDouble(num -> num.getSalary())
				.sum();
		System.out.println("the Sum of Salaries for Employees with Names Containing 'Smith' :" + sum);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			31. Find the Names of Employees Aged 30-40 with Salaries Between $50,000 and $60,000:
//					   - Retrieve the names of employees aged 30-40 with salaries between $50,000 and $60,000.
		System.out.println(RED
				+ "******Retrieve the names of employees aged 30-40 with salaries between $50,000 and $60,000.*******"
				+ RESET);
		list.stream().filter(num -> (num.getAge() >= 30 && num.getAge() <= 40)
				&& (num.getSalary() >= 50000 && num.getSalary() <= 60000)).forEach(System.out::println);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			32. Calculate the Total Number of Employees:
//			- Determine the total count of employees.
		System.out.println(RED + "******** Determine the total count of employees.*******" + RESET);
		long count = list.stream().count();
		System.out.println("the total count of employees : " + count);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			33. Find the Most Common Age Among Employees:
//			- Determine the age that is most common among the employees.
		System.out.println(RED + "******Determine the age that is most common among the employees.***" + RESET);
		Integer integer = list.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.counting())) // grouping
																												// ages
																												// and
																												// count
				.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).get();
		System.out.println("The most common among the employees : " + integer);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			34. Find the Median Salary:
//			   - Calculate the median salary of all employees.

		System.out.println(RED + "********Calculate the median salary of all employees.******" + RESET);
		List<Employee> list2 = list.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).toList();
		int size = list2.size();
		if (size % 2 == 0) {
			double s = list2.get(size / 2 - 1).getSalary();
			double s1 = list2.get(size / 2).getSalary();
			System.out.println((s + s1) / 2.0);
		} else {
			System.out.println(list2.get(size / 2).getSalary());
		}
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			35. Group Employees by Age and Count:
//			- Group employees by age and count the number of employees in each age group.
		System.out.println(RED + "*******Group employees by age and count******" + RESET);
		list.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.counting()))
				.forEach((key, value) -> System.out.println(key + " - " + value));
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			36. Find the Employee with the Longest Name:
//			   - Find the employee with the longest name.
		System.out.println(RED + "********Find the employee with the longest name.****" + RESET);
		Employee employee2 = list.stream().max((p1, p2) -> p1.getName().length() - p2.getName().length()).get();
		System.out.println("the employee with the longest name : " + employee2);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			37. Calculate the Sum of Salaries for Each Age:
//			   - Calculate the sum of salaries for each distinct age in a map.
		System.out.println(
				RED + "***********Calculate the sum of salaries for each distinct age in a map*******" + RESET);
		set.clear();
		list.stream().filter(k -> !set.add(k.getAge()))
				.collect(Collectors.groupingBy(Employee::getAge, Collectors.summingDouble(Employee::getSalary)))
				.forEach((key, value) -> System.out.println(key + " - " + value));
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			38. Sort Employees by Age, Then by Salary:
//			   - Sort employees first by age in ascending order, and then by salary in descending order.
		System.out.println(RED
				+ "**********Sort employees first by age in ascending order, and then by salary in descending order*******"
				+ RESET);
		list.stream()
				.sorted(Comparator.comparingInt(Employee::getAge)
						.thenComparing(Comparator.comparingDouble(Employee::getSalary).reversed()))
				.forEach(System.out::println);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			39. Find Employees Whose Names Contain More Than One Word:
//			   - Retrieve employees whose names consist of more than one word.
		System.out
				.println(RED + "***********Retrieve employees whose names consist of more than one word.*****" + RESET);
		list.stream().filter(k -> k.getName().length() > 1).forEach(System.out::println);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);

//			40. Find the Two Highest Paid Female Employees:
//			   - Find and display the names of the two highest-paid female employees.
		System.out.println(
				RED + "**********Find and display the names of the two highest-paid female employees.*****" + RESET);
		list.stream().filter(k -> k.getGender().equals("Female"))
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(2)
				.forEach(System.out::println);
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			41. Find the Employee with the Highest Salary in Each Gender:
//			   - Find the employee with the highest salary for each gender (male and female).
		System.out.println(RED
				+ "******Find the employee with the highest salary for each gender (male and female).*****" + RESET);
		list.stream()
				.collect(Collectors.toMap(Employee::getGender, k -> k,
						(e1, e2) -> e1.getSalary() >= e2.getSalary() ? e1 : e2))
				.forEach((key, value) -> System.out.println(key + "-" + value));
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//			42. Retrieve Employees with Unique Names:
//			   - Find employees with unique names (no duplicate names in the list).
		System.out
				.println(RED + "*******Find employees with unique names (no duplicate names in the list).****" + RESET);
		list.stream().map(str -> str.getName()).distinct().forEach(System.out::println);
		System.out.println(YELLOW
				+ "========================================================================================" + RESET);
		list.stream().filter(k -> set2.add(k.getName())).forEach(System.out::println);
		set2.clear();
		System.out.println(GREEN
				+ "========================================================================================" + RESET);
//		43. Find the Names of Employees in Uppercase:
//		- Get a list of employee names in uppercase.
		System.out.println(RED + "*******Get a list of employee names in uppercase.*****" + RESET);
		list.stream().map(str -> str.getName().toUpperCase()).forEach(System.out::println);
		System.out.println(YELLOW
				+ "========================================================================================" + RESET);

		list.stream().filter(k -> k.getName().equals(k.getName().toUpperCase())).forEach(System.out::println);
		//list.stream().filter(k -> k.getName().trim().equals(k.getName().trim().toUpperCase())).forEach(System.out::println);
		list.stream()
	    .peek(k -> System.out.println("Comparing: [" + k.getName() + "] with [" + k.getName().toUpperCase() + "]"))
	    .filter(k -> k.getName().equals(k.getName().trim().toUpperCase()))
	    .forEach(System.out::println);
		System.out.println(GREEN+ "========================================================================================" + RESET);
//		44. Calculate the Salary Range (Min-Max) for Each Age Group:
//		   - Calculate the salary range (minimum and maximum) for each distinct age group.
		System.out.println(RED+"******Calculate the salary range (minimum and maximum) for each distinct age group.****"+RESET);
		list.stream()
		.collect(Collectors.
				groupingBy(Employee::getAge,
						Collectors.collectingAndThen(Collectors.toList(),
								employees->
						{
							double min = employees.stream()
									.mapToDouble(Employee::getSalary)
									.min().orElseThrow();
							double maxs = employees.stream()
									.mapToDouble(Employee::getSalary)
									.max().orElseThrow();
							Map<String,Double> map = new HashMap<>();
							map.put("min", min);
							map.put("max", maxs);
							return map;
						}))).
		forEach((age,salary)->
		System.out.println
		("Age : "+age+" - "+"Min Salary : "+salary.get("min")+" Max Salary : "+salary.get("max")));
		System.out.println(GREEN+ "========================================================================================" + RESET);

		//		45. Filter Employees by First Name Initial:
//		   - Retrieve employees whose first name starts with a specific initial (e.g., 'A').
		System.out.println(RED+"********Retrieve employees whose first name starts with a specific initial (e.g., 'A').******"+RESET);
		list.stream().filter(str->str.getName().startsWith("A")).forEach(System.out::println);
		System.out.println(GREEN+ "========================================================================================" + RESET);
//		46. Group Employees by Age and List Only Unique Salaries:
//		   - Group employees by age and display a list of unique salaries for each age group.
		System.out.println(RED+"********Group employees by age and display a list of unique salaries for each age group.*****"+RESET);
		list.stream().collect(Collectors.groupingBy(Employee::getAge,Collectors.mapping(Employee::getSalary,Collectors.toSet()))).forEach((p1,p2)->System.out.println("Employees age "+p1+" and unique salaries"+p2));
		System.out.println(GREEN+ "========================================================================================" + RESET);

//		47. Find Employees with the Same Salary:
//			   - Identify and display employees who have the same salary.
		System.out.println(RED+"*****Identify and display employees who have the same salary.****"+RESET);
		list.stream()
		.collect(Collectors.groupingBy(Employee::getSalary))
		.entrySet()
		.stream() // k is entry
		.filter(k -> k.getValue().size()>1)
		.forEach(entry ->  // Map (Double , List<>)
		{
			System.out.println(entry.getKey());
			entry.getValue().forEach(System.out::println);

		});
		System.out.println(GREEN+ "========================================================================================" + RESET);
//		48. Find the Employee with the Shortest Name Among Male Employees:
//		   - Find the male employee with the shortest name.
		System.out.println(RED+"******Find the male employee with the shortest name.******"+RESET);
		Employee employee4 = list.stream()
		.filter(k->k.getGender().equals("Male"))
		.min((p1, p2) -> Integer.compare(p1.getName().length(), p2.getName().length()))
		.orElseThrow();
		System.out.println(employee4);
		System.out.println(GREEN+ "========================================================================================" + RESET);

//		49. Find the Most Common Salary Value:
//		   - Determine the salary value that appears most frequently among the employees.
		System.out.println(RED+"************Determine the salary value that appears most frequently among the employees.********"+RESET);
		Double orElseThrow4 = list.stream()
		.collect(Collectors.groupingBy(Employee::getSalary , Collectors.counting()))
		.entrySet()
		.stream()
		.max(Map.Entry.comparingByValue())
		.map(Map.Entry::getKey).orElseThrow();
		System.out.println("The most appears frequently among the employees"+orElseThrow4);
		System.out.println(GREEN+ "========================================================================================" + RESET);

//		50. Find the Oldest Employee with the Lowest Salary:
//		   - Find the oldest employee with the lowest salary.
		System.out.println(RED+"*******Find the oldest employee with the lowest salary.******"+RESET);
		Employee employee5 = list.stream()
		.filter(k-> k.getAge()==list.stream().mapToInt(Employee::getAge).max().orElseThrow())
		.min(Comparator.comparingDouble(Employee::getSalary)).get();
		System.out.println(employee5);
		System.out.println(GREEN+ "========================================================================================" + RESET);

	



	}
}
