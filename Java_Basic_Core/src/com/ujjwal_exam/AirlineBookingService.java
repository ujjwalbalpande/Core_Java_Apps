package com.ujjwal_exam;
import java.util.*;
public class AirlineBookingService
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int passengerId=Integer.parseInt(sc.nextLine());
        String passengerName=sc.nextLine();
        String departureCity=sc.nextLine();
        String destinationCity=sc.nextLine();
        int distance=Integer.parseInt(sc.nextLine());
        String phone=sc.nextLine();

        AirlineBookingService abs = new AirlineBookingService();
        AirlinePassenger alp =new AirlinePassenger(passengerId, passengerName, departureCity, destinationCity, distance, phone) ;
        if (!abs.isExistingPassenger(alp)) {
            abs.addPassenger(alp);
        }
        abs.calculateFare(alp);
          
    }
     private ArrayList<AirlinePassenger> ap = new ArrayList<AirlinePassenger>();
    public void addPassenger(AirlinePassenger passenger)
    {
       
        ap.add(passenger);
        System.out.println("Passenger "+passenger.getPassengerName()+" added.");
    }
    public boolean isExistingPassenger(AirlinePassenger passenger)
    {
        if(ap.contains(passenger.getPhone()))
        {
            System.out.println("Passenger "+passenger.getPassengerName()+" already exists.");
            return true;
        }
        else
        {
            return false;
        }
        
    }
    
	public void calculateFare(AirlinePassenger passenger)
    {
        double fare=0.0;
        if(!ap.contains(passenger))
        {
        	fare=0;
            System.out.println(passenger.getPassengerName()+" please pay your fare of Rs."+fare);
        }
        else if(passenger.getDistance()<=500)
        {
            fare=1500;
            System.out.println(passenger.getPassengerName()+" please pay your fare of Rs."+fare);
        }
        else if(passenger.getDistance()>500)
        {
            fare=1500 +( 10 * passenger.getDistance());
            System.out.println(passenger.getPassengerName()+" please pay your fare of Rs."+fare);
        }
        
    }
}
class AirlinePassenger
{
    private int passengerId;
    private String passengerName;
    private String departureCity;
    private String destinationCity;
    private int distance;
    private String phone;

    public AirlinePassenger()
    {
        
    }
    public AirlinePassenger(int passengerId, String passengerName, String departureCity, String destinationCity,int distance, String phone
)
    {
        this.passengerId=passengerId;
        this.passengerName=passengerName;
        this.departureCity=departureCity;
        this.destinationCity=destinationCity;
        this.distance=distance;
        this.phone=phone;
    }
	public int getPassengerId()
	{
		return passengerId;
	}
	public void setPassengerId(int passengerId) 
	{
		this.passengerId = passengerId;
	}
	public String getPassengerName() {
		return passengerName;
	}
	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}
	public String getDepartureCity() 
	{
		return departureCity;
	}
	public void setDepartureCity(String departureCity) 
	{
		this.departureCity = departureCity;
	}
	public String getDestinationCity() 
	{
		return destinationCity;
	}
	public void setDestinationCity(String destinationCity) 
	{
		this.destinationCity = destinationCity;
	}
	public int getDistance()
	{
		return distance;
	}
	public void setDistance(int distance)
	{
		this.distance = distance;
	}
	public String getPhone() 
	{
		return phone;
	}
	public void setPhone(String phone)
	{
		this.phone = phone;
	}
    
}
