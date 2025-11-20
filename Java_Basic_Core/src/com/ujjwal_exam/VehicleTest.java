package com.ujjwal_exam;

public class VehicleTest
{
	public static void main(String []arge)
	{
		System.out.println("CarDetails:");
		System.out.println("===========\n");
		Car car =new Car("Audi","Q8", 2021, 4);
		System.out.println(car);
		System.out.println("Bike Details:");
		System.out.println("=============\n");
		Bike bike = new Bike("Yamha", "MT-07", 2020,"Sports");
		System.out.println(bike);
		
	}
	
}

class Vehicle
{
    protected String make;
    protected String model;
    protected int year;
    public Vehicle(String make, String model, int year)
    {
        this.make = make;
        this.model = model;
        this.year = year;
    }
	@Override
	public String toString() {
		return "Vehicle [make=" + make + ", model=" + model + ", year=" + year + "]";
	}
    
}
class Car extends Vehicle
{
    protected int numberOfDoors;
    public Car(String make, String model, int year, int numberOfDoors)
    {
        super(make,model,year);
        this.numberOfDoors = numberOfDoors;
    }
	@Override
	public String toString() {
		return "Car [make=" + make + ", model=" + model + ", year=" + year + ", numberOfDoors=" + numberOfDoors + "]";
	}
    

}
class Bike extends Vehicle
{
    protected String type;
    public Bike(String make, String model, int year, String type)
    {
        super(make,model,year);
        this.type=type;
    }
	@Override
	public String toString() {
		return "Bike [make=" + make + ", model=" + model + ", year=" + year + ", type=" + type + "]";
	}
    

}
