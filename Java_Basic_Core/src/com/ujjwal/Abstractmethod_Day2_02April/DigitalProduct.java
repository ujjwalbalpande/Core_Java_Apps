package com.ujjwal.Abstractmethod_Day2_02April;

public class DigitalProduct extends ProductShop 
{
	private String licenseKey;
	
	
	

	public DigitalProduct(String name, double price, String category, String licenseKey)
	{
		super(name, price, category);
		this.licenseKey = licenseKey;
	}

	@Override
	public void applyDiscount(double percentage) 
	{
		double discount = (getPrice()* percentage)/100;
		//System.out.println("Discount : "+percentage+"%");
		System.out.println("License Key : "+licenseKey);
		System.out.println("Discount applied : "+discount);
		double d1=this.getPrice()-discount;
		this.setPrice(d1);
		System.out.println("New Price : "+d1);
		
	}

	@Override
	public double calculateTax() 
	{
		return (super.getPrice()*5)/100;

	}

	@Override
	public String toString()
	{
		return super.toString()+"New Price :"+ calculateTax() ;
	}
	
	
}
