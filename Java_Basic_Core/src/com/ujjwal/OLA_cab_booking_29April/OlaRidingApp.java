package com.ujjwal.OLA_cab_booking_29April;

public class OlaRidingApp {

	public static void main(String[] args) throws InterruptedException
	{
		RideRequest ride = new RideRequest();
		ride.start();
		ride.join();
		
		FareCalculation fare = new FareCalculation();
		fare.start();
		fare.join();
		
		DriverAssignment driver = new DriverAssignment();
		driver.start();
		driver.join();		
		
		LiveTracking live = new LiveTracking();
		live.start();
		live.join();
		
		PaymentProcessing pay = new PaymentProcessing();
		pay.start();
		pay.join();
		
//		new Thread(
//				new Thread()
//				{
//					@Override 
//					public void run()
//					{
//						
//						System.out.println("Requesting user rating...");
//						try 
//						{
//							Thread.sleep(1000);
//							System.out.println("User rated the ride: 5 star");
//						}
//						catch (InterruptedException e) 
//						{
//							e.printStackTrace();
//						}
//					}
//				}
//				
//				).start();
		
		new Runnable() {
			
			@Override
			public void run() {
				System.out.println("Requesting user rating...");
				try 
				{
					Thread.sleep(1000);
					System.out.println("User rated the ride: 5 star");
				}
				catch (InterruptedException e) 
				{
					e.printStackTrace();
				}
			}
		}.run();

		
//		RatingSystem rate = new RatingSystem();
//		rate.start();
//		rate.join();
	}

}
