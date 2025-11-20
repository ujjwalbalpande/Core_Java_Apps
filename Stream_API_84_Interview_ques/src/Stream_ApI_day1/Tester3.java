package Stream_ApI_day1;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Tester3 {

	
		private static final String RED = "\033[1;31m"; // RED
		private static final String RESET = "\u001B[0m"; // Text Reset
		private static final String GREEN = "\033[1;32m"; // GREEN
		private static final String YELLOW = "\033[1;33m"; // YELLOW

		public static void main(String[] args) 
		{

			List<Employee> list = EmployeeAdder.addDetails();
			Set<Integer> set = new HashSet<>();
			Set<String> set2 = new HashSet<>();
			System.out.println(GREEN+ "========================================================================================" + RESET);
			System.out.println(RED + "\t\t\t\t\tQuestion 51 to 83 solutions" + RESET);
			System.out.println(GREEN+ "========================================================================================" + RESET);
//			51. Filter Employees by Gender:
//			   - Retrieve a list of all female employees.
			System.out.println(RED+"****** Retrieve a list of all female employees.****"+RESET);
			list.stream().filter(str->str.getGender().equalsIgnoreCase("female")).forEach(System.out::println);
			System.out.println(GREEN+ "========================================================================================" + RESET);
//			52. Filter Employees by Age:
//			   - Get a list of employees older than 30 years.
			System.out.println(RED+"*************Get a list of employees older than 30 years.********"+RESET);
			list.stream().filter(num->num.getAge()>30).forEach(System.out::println);
			System.out.println(GREEN+ "========================================================================================" + RESET);
//			53. Filter Employees by Salary:
//			   - Find employees with a salary greater than $50,000.
			System.out.println(RED+"******Find employees with a salary greater than $50,000.******"+RESET);
			list.stream().filter(k->k.getSalary()>50000).forEach(System.out::println);
			System.out.println(GREEN+ "========================================================================================" + RESET);
//			54. Map Employee Names:
//			   - Create a list of employee names (Strings).
			System.out.println(RED+"******Create a list of employee names (Strings).******"+RESET);
			list.stream().map(k->k.getName()).toList().forEach(System.out::println);
			System.out.println(GREEN+ "========================================================================================" + RESET);


//			55. Calculate Average Salary:
//			   - Calculate the average salary of all employees.
			System.out.println(RED+"*********Calculate the average salary of all employees.****"+RESET);
			Double collect3 = list.stream().collect(Collectors.averagingDouble(Employee::getSalary));
			System.out.println("the average salary of all employees : "+collect3);
			System.out.println(GREEN+ "========================================================================================" + RESET);

			

	}

}
