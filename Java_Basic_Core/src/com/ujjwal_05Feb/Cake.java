package com.ujjwal_05Feb;

public abstract class Cake {

	private String shape;
	   private String flavor;
	   private int quantity;
	   private double price;
	public String getShape() {
		return shape;
	}
	public void setShape(String shape) {
		this.shape = shape;
	}
	public String getFlavor() {
		return flavor;
	}
	public void setFlavor(String flavor) {
		this.flavor = flavor;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Cake [shape=" + shape + ", flavor=" + flavor + ", quantity=" + quantity + ", price=" + price + "]";
	}
	   
}
