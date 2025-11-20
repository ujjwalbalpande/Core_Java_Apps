package com.ujjwal_customException_21April;

public class CarUser 
{

	public static void main(String[] args)
	{
	 try {
		CarTest.puncture("Puncure");
		
			CarTest.carHeat(41);
			CarTest.Stop("stop");
	
	} catch (CarPunctureException |CarHeatException|CarStoppedException  e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
	}

	}

}
