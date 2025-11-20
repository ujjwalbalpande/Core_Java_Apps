package com.ujjwal.ITC_Order_Delivery_System_02May;

public class Restaurant 
{
	private String name;
	private String order; 
	private boolean isOrderReady = false;
	
	public Restaurant(String name)
	{
		super();
		this.name = name;
		
		
	}
	public synchronized void placeOrder(String order) 
	{
		this.order=order;
		try 
		{
			System.out.println("Waiter: Placed order for "+ order);
			if(!isOrderReady)
			{
				wait();
				System.out.println("Waiter: Serving the "+order);
			}
			
			
			
		} 
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}
	}
	public synchronized void prepareOrder()
	{
		if(!isOrderReady)
		{
			System.out.println("Chef: Preparing"+this.order);
			
			try
			{
				Thread.sleep(2000);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
			this.isOrderReady = true;
			System.out.println("Chef: "+this.order+" is ready!");
			notify();
			
		}
	}
	
	

	
}