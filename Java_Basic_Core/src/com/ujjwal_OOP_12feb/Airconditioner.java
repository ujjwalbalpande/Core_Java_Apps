package com.ujjwal_OOP_12feb;
import java.util.*;
public class Airconditioner
{
	int airConditionerId;
	String airConditionerName;
	double airConditionerPrice;
	
	public void setAirConditionerData() 
	{
		System.out.println("\t\t-:Details of AirConditioner:-\t\t");
		System.out.println("\t\t=================================\t\t");
		Scanner sc = new Scanner(System.in);
		System.out.print("The AC(Air Conditioner) Id is : ");
		airConditionerId=sc.nextInt();
		System.out.print("The AC(Air Conditioner) Name is : ");
		airConditionerName=sc.nextLine();
		airConditionerName=sc.nextLine();
		System.out.print("The AC(Air Conditioner) Price is : ");
		airConditionerPrice=sc.nextDouble();
		
		sc.close();
		
		
	}
	public void getAirConditionerData() 
	{
		System.out.println("----------------------------------------------------");

		System.out.println("The AC(Air Conditioner) Id is : "+airConditionerId);
		System.out.println("The AC(Air Conditioner) Name is : "+airConditionerName);
		System.out.println("The AC(Air Conditioner) Price is : "+airConditionerPrice);
		
	}
}
