//Write a  program in Java that will generate and print the bill at Dominos for four chicken rolls 
//(@ Rs 60 per chicken rolls) and three vegetable puffs (@ Rs 25 per vegetable puffs). 
//There is a special discount of Rs 50 on the final bill amount. Calculate and print final bill as 
//well as all item bill.

package com.ujjwal_Day01_30Jan;

public class DominosBill {
	
	public static void main(String [] args)
	{
	System.out.println(" -: Menu :- ");
	System.out.println(" 1) Rs 60 per chicken rolls.");
	System.out.println(" 2) Rs 25 per vegetable puffs.");
	System.out.println("=====================================================================");

	//System.out.println("Enter the number of chickens Roll :");
	int No_chicken_rolls = Integer.parseInt(args[0]);
	//System.out.println("Enter the number of Vegetable puffs :");
	int No_vegetable_puffs = Integer.parseInt(args[1]);

	float Total_Price_of_Roll= 60 * No_chicken_rolls;
	float Total_Price_of_Puffs= 25 * No_chicken_rolls;

	float Total_bill = Total_Price_of_Roll + Total_Price_of_Puffs;

	System.out.println("Total Bill Generated without discount : "+Total_bill);
	System.out.println("Total Bill Generated After Rs.50 discount : "+(Total_bill-50));
	}
}

