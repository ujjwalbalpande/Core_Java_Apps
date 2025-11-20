package com.ujjwal_OOP_11Feb;

public class FanFunction {

	public static void main(String[] args) 
	{
		Fan fan=new Fan();
		fan.nameOfFan = "Havells_Ambrose";
		fan.nameOfCoil=" Mitsubishi_Electric";
		fan.numberOfWings=4;
		System.out.println("-:Detail of Fan :-");
		System.out.println("=============================");
		
		fan.switchOn();
		System.out.println("==========================================================");
		fan.switchOff();

	}

}
