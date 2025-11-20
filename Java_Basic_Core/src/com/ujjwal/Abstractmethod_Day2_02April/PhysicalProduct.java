package com.ujjwal.Abstractmethod_Day2_02April;

public class PhysicalProduct extends ProductShop 
{
	double shippingWeight; 
	
	
	public PhysicalProduct(String name, double price, String category, double shippingWeight)
	{
		super(name, price, category);
		this.shippingWeight = shippingWeight;
		
	}

	@Override
	public void applyDiscount(double percentage)
	{
		System.out.println("Shipping Weight : "+this.shippingWeight);
		double discount = (getPrice()* percentage)/100;
		//System.out.println("Discount : "+percentage+"%");
		System.out.println("Discount applied : "+discount);
		System.out.println("New Price : "+(getPrice()- discount));
		this.setPrice(this.getPrice()-discount);

	}

	@Override
	public double calculateTax() 
	{
		return (super.getPrice()*0.07)/100;
	}
	public double calculateShippingCost()
	{
		double shipPrice = this.shippingWeight * 5;
		return shipPrice;
	}

	@Override
	public String toString() {
		return "Tax RS : " + calculateTax() + "\nShipping Cost : "
				+ calculateShippingCost();
	}

}
