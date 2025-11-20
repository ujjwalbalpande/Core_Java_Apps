package com.ujjwal.Abstractmethod_Day2_02April;

public abstract class ProductShop
{
	private String name; 
	private double price;   
	private String category;
	
	public ProductShop(String name, double price, String category) 
	{
		super();
		if(name==null || name.isEmpty())
		{
			System.out.println("Product name cannot be empty or null.");
			System.exit(0);
		}
		this.name = name;
		if(price<=0)
		{
			System.out.println("Price cannot be negative.");
			System.exit(0);
		}
		this.price = price;
		if(category==null || category.isEmpty())
		{
			System.out.println("Category cannot be empty or null.");
			System.exit(0);
		}
		this.category = category;
	} 
	public abstract void applyDiscount(double percentage);
	public abstract double calculateTax();
	
	public double getPrice() 
	{
		return price;
	}
	public void setPrice(double price) 
	{
		this.price = price;
	}
	@Override
	public String toString() 
	{
		return "ProductShop [name=" + name + ", price=" + price + ", category=" + category + "]";
	}
	
	
	
	
}
