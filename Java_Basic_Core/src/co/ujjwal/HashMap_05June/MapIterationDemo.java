package co.ujjwal.HashMap_05June;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;
import java.util.Vector;

public class MapIterationDemo
{
    public static void main(String [] args)
    {
        HashMap<String,Integer> student=new HashMap<>();
        Scanner sc =new Scanner(System.in);
        int size=Integer.parseInt(sc.nextLine());
        for(int i=1;i<=size;i++)
        {
            String name=sc.nextLine();
            Integer id =Integer.parseInt(sc.nextLine()); 
            student.put(name,id);
        }
        System.out.println("Using Iterator:");
       for(Map.Entry<String,Integer> entry:student.entrySet())
       {
    	   System.out.println(entry.getKey()+" -> "+entry.getValue());
       }
       System.out.println("\nUsing Enumeration:");
      
       Set<Entry<String, Integer>> keySet = student.entrySet();
       Vector<Entry<String, Integer>> vector=new Vector<Entry<String, Integer>>(keySet);
       Enumeration<Entry<String, Integer>> enumeration=vector.elements();
       while(enumeration.hasMoreElements())
       {
        Entry<String, Integer> next = enumeration.nextElement();
    	   System.out.println(next.getKey()+" -> "+next.getValue());
       }
       System.out.println("\nUsing forEach method:");
       student.forEach((name,id)->System.out.println(name+" -> "+id));
    }
}
/*
Program Questions
MapIterationDemo
Retrieving All Entries from a Map Using Different Cursor Objects and forEach Method
Objective:
Write a Java program to retrieve and print all entries from a HashMap using different cursor objects (Iterator, Enumeration) and the forEach method. This program will demonstrate how to iterate over a HashMap using various techniques.

Instructions:
Create a HashMap to store student names (as keys) and their IDs (as values).
Add some student names and their corresponding IDs to the HashMap.
Retrieve and print all entries from the HashMap using:
-> entryset method
-> Enumeration (Note: Enumeration cannot be directly used with HashMap, so use Collections.enumeration)
-> forEach method
Ensure each method prints the student names and IDs in a readable format.

Test Cases:
Test Case 1:
Input:

Enter number of students to add: 2
Enter student name: Alice
Enter student ID: 101
Enter student name: John
Enter student ID: 102

Expected Output:

Using Iterator:
Alice -> 101
John -> 102

Using Enumeration:
Alice -> 101
John -> 102

Using forEach method:
Alice -> 101
John -> 102

Test Case 2:
Input:

Enter number of students to add: 3
Enter student name: mike
Enter student ID: 201
Enter student name: Emma
Enter student ID: 202
Enter student name: Steve
Enter student ID: 203

Expected Output:


Using Iterator:
Steve -> 203
mike -> 201
Emma -> 202

Using Enumeration:
Steve -> 203
mike -> 201
Emma -> 202

Using forEach method:
Steve -> 203
mike -> 201
Emma -> 202
*/