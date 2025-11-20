package co.ujjwal.HashMap_05June;

import java.util.HashMap;
import java.util.Map;

public class FruitInventoryManagement {

	public static void main(String[] args) 
	{
		Map<String,Integer> fruit =new HashMap< >();
        fruit.put("Apple",50);
        fruit.put("Banana",30);
        fruit.put("Orange",20);
        Integer value = fruit.get("Apple");
        Integer value2 = fruit.get("Banana");
        Integer value3 = fruit.get("Orange");
        System.out.println("Added Apple: " + value);
        System.out.println("Added Banana: " + value2);
        System.out.println("Added Orange: " + value3);
        System.out.println("Total number of entries: "+fruit.size());
        if(fruit.isEmpty())
        {
        	System.out.println("HashMap is empty.\n");
        	
        }
        else{
            System.out.println("HashMap is not empty.\n");
        }
        System.out.println("Quantity for Apple: "+value);
        System.out.println("Quantity for Apple: "+value2+"\n");
        if(fruit.containsKey("Orange"))
        {
            System.out.println("Orange exists in the records.");
        }
        else{
        System.out.println("Orange in the records.");
        }
        if(fruit.containsKey("Mango"))
        {
            System.out.println("Mango exist in the records.\n");
        }
        else{
        System.out.println("Mango does not exist in the records.\n");
        }
        if(fruit.containsValue(20))
        {
            System.out.println("Quantity 20 exists in the records.");
        }
        else{
        System.out.println("Quantity 20 not exists in the records.");
        }
        if(fruit.containsValue(100))
        {
            System.out.println("Quantity 100 exists in the records.");
        }
        else{
        System.out.println("Quantity 100 not exists in the records.");
        }
	}

}
