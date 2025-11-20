package com.ujjwal.OLA_cab_booking_29April;

public class OLA {

	public static void main(String[] args)
	{
		new Thread(
				new Thread()
				{
					@Override 
					public void run()
					{
						System.out.println("Anonymous Thread");
					}
				}
				
				).start();

	}

}





//public static void main(String[] args) throws InterruptedException
//{
//	RideRequest ride = new RideRequest();
//	ride.start();
//	ride.join();
//	
//	FareCalculation fare = new FareCalculation();
//	fare.start();
//	fare.join();
//	
//	DriverAssignment driver = new DriverAssignment();
//	driver.start();
//	driver.join();		
//	
//	LiveTracking live = new LiveTracking();
//	live.start();
//	live.join();
//	
//	PaymentProcessing pay = new PaymentProcessing();
//	pay.start();
//	pay.join();
//	
//	RatingSystem rate = new RatingSystem();
//	rate.start();
//	rate.join();
//}