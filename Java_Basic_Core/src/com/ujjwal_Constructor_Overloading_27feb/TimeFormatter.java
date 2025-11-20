package com.ujjwal_Constructor_Overloading_27feb;

public class TimeFormatter 
{
	private int hours;
	private int minutes;
	private int second;
	public TimeFormatter()
	{
		super();
		this.hours = hours;
		this.minutes = minutes;
		this.second = second;
	}
	public TimeFormatter(int hours, int minutes, int second)
	{
		super();
		this.hours = hours;
		this.minutes = minutes;
		this.second = second;
	}
	public void show()
	{
		 System.out.println("hours : "+this.hours+" minutes : "+this.minutes+" seconds : "+this.second); 
	}
	
	public static TimeFormatter add(TimeFormatter t1, TimeFormatter t2) {
		int resultHour = t1.hours + t2.hours;
		int resultMinutes = t1.minutes + t2.minutes;
		int resultSeconds = t1.second + t2.second;
		//if(resu)
		if(resultHour > 24) {
			
		}
		if(resultMinutes > 60) {
			resultHour++;
			resultMinutes -= 60;
		}
		if(resultSeconds > 60) {
			resultMinutes++;
			resultSeconds -= 60;
		}
			
			return new TimeFormatter(resultHour, resultMinutes, resultSeconds);
		
	}
	
	
}
