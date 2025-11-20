package com.ujjwal_Constructor_Overloading_27feb;

public class TimerDemo 
{
public static void main(String [] args)
{
	TimeFormatter time =new TimeFormatter( 2,30,40 );
	//time.show();
	//System.out.println("=============================================");
	TimeFormatter time1 =new TimeFormatter( 4,40,21 );
	//time1.show();
	
	TimeFormatter t = TimeFormatter.add(time, time1);
	t.show();
	
}
}
