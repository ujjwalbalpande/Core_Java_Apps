package com.ujjwal.Inheritance_11march;

import java.util.Scanner;

public class MainTicket {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		// System.out.println("eneter the choice...");
		 int ch=Integer.parseInt(sc.nextLine());
		 switch (ch) {
		case 1:
			
			String eventName1 = sc.nextLine();
			int seatNumber1 = sc.nextInt();
			double price1 = sc.nextDouble();
			boolean studentDiscount = sc.nextBoolean();
			
			StudentTicket studentTicket = new StudentTicket(eventName1, seatNumber1, price1, studentDiscount); 
			System.out.println("Student Ticket:");
			System.out.println("Event: "+studentTicket.getEventName());
			System.out.println("Seat Number: "+studentTicket.getSeatNumber());
			System.out.println("Price: $"+studentTicket.getPrice());
			System.out.println("Student Discount: "+studentTicket.isStudentDiscount());
			break;
		case 2 :
			String eventName = sc.nextLine();
			int seatNumber = sc.nextInt();
			double price = sc.nextDouble();
			String specialAccess = sc.nextLine();
			VIPTicket vipTicket = new VIPTicket(eventName, seatNumber, price,specialAccess); 
			System.out.println("VIP Ticket:");
			System.out.println("Event: "+vipTicket.getEventName());
			System.out.println("Seat Number: "+vipTicket.getSeatNumber());
			System.out.println("Price: $"+vipTicket.getPrice());
			System.out.println("Special Access: "+vipTicket.getSpecialAccess());
			break;
		default:
			 System.out.println("invalid Ticket Type");
			break;
		}
		
		sc.close();
	
	}
}
/*
// * import java.util.Scanner;
//
//public class MainTicket {
//
//	public static void main(String[] args)
//	{
//		Scanner sc = new Scanner(System.in);
//		
//		 
//		 int ch=Integer.parseInt(sc.nextLine());
//		 switch (ch) {
//		case 1:
//			
//			String eventName1 = sc.nextLine();
//			int seatNumber1 = sc.nextInt();
//			double price1 = sc.nextDouble();
//			boolean studentDiscount = sc.nextBoolean();
//			
//			StudentTicket studentTicket = new StudentTicket(eventName1, seatNumber1, price1, studentDiscount); 
//			System.out.println("Student Ticket:");
//			System.out.println("Event: "+studentTicket.getEventName());
//			System.out.println("Seat Number: "+studentTicket.getSeatNumber());
//			System.out.println("Price: $"+studentTicket.getPrice());
//			System.out.println("Student Discount: "+studentTicket.isStudentDiscount());
//			break;
//		case 2 :
//			String eventName = sc.nextLine();
//			int seatNumber = sc.nextInt();
//			double price = sc.nextDouble();
//			sc.nextLine();
//			String specialAccess = sc.next();
//			VIPTicket vipTicket = new VIPTicket(eventName, seatNumber, price,specialAccess); 
//			System.out.println("VIP Ticket:");
//			System.out.println("Event: "+vipTicket.getEventName());
//			System.out.println("Seat Number: "+vipTicket.getSeatNumber());
//			System.out.println("Price: $"+vipTicket.getPrice());
//			System.out.println("Special Access: "+vipTicket.getSpecialAccess());break;
//		default:
//		 System.out.println("invalid Ticket Type");
//
//			break;
//		}
//		
//		sc.close();
//	}
//
//}
//class Ticket 
//{
//	private String eventName;
//	private int seatNumber;
//	private double price;
//	
//	public Ticket(String eventName, int seatNumber, double price)
//	{
//		super();
//		this.eventName = eventName;
//		if(seatNumber<=0)
//		{
//			System.out.println("Error Invalid Input");
//			System.exit(0);
//		}
//		else
//		{
//			this.seatNumber = seatNumber;
//		}
//if(price<=0)
//		{
//			System.out.println("Error Invalid Input");
//			System.exit(0);
//		}
//		else
//		{
//			this.price = price;
//		}
//		
//		
//	}
//
//	public String getEventName() 
//	{
//		return eventName;
//	}
//
//	public void setEventName(String eventName)
//	{
//		this.eventName = eventName;
//	}
//
//	public int getSeatNumber() 
//	{
//		return seatNumber;
//	}
//
//	public void setSeatNumber(int seatNumber) 
//	{
//		this.seatNumber = seatNumber;
//	}
//
//	public double getPrice()
//	{
//		return price;
//	}
//
//	public void setPrice(double price) 
//	{
//		this.price = price;
//	}
//	
//}
//class VIPTicket extends Ticket
//{
//	private String specialAccess;
//
//	public VIPTicket(String eventName, int seatNumber, double price, String specialAccess) 
//	{
//		super(eventName, seatNumber, price);
//		this.specialAccess = specialAccess;
//	}
//
//	public String getSpecialAccess() 
//	{
//		return specialAccess;
//	}
//
//	public void setSpecialAccess(String specialAccess) 
//	{
//		this.specialAccess = specialAccess;
//	}
//	
//}
//class StudentTicket extends Ticket 
//{
//	private boolean studentDiscount;
//
//	public StudentTicket(String eventName, int seatNumber, double price, boolean studentDiscount) 
//	{
//		super(eventName, seatNumber, price);
//		this.studentDiscount = studentDiscount;
//	}
//
//	public boolean isStudentDiscount() {
//		return studentDiscount;
//	}
//
//	public void setStudentDiscount(boolean studentDiscount) {
//		this.studentDiscount = studentDiscount;
//	} 
//	
//}
//
//*/
// */