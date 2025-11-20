package com.ujjwal.ExceptionDay3_17April;

import java.util.Arrays;
import java.util.Scanner;
class Person {
	
}
public class ArrayStoreExample 
{

	public static void storeObjects()
	{
		Object[] obj = new String[3];
		obj[0] = 101;
		obj[1] = true;
		obj[2] = "One";
		
		for(Object o : obj) {
			System.out.println(o);
		}
	}
	public static void main(String[] args) 
	{

		try {
		
		storeObjects();
		}catch(ArrayStoreException a) {
			//System.err.println(a);
			a.printStackTrace();
//			System.out.println(a.getMessage());
//			System.out.println(a.getLocalizedMessage());
		}
		

	}

}
/*
 *                                  Object
 *                  ______________________________________________
 *                  |                 |                        |        
 *                 Person              byte[]                 Object[]
 *                |      |             short[]                   |                   |  
 *             Student  Faculty        char[]                 Person[]             String[]
 *                                     int[]               Student[]  Faculty[]
 *                                     long[]
 *                                     float[]
 *                                     double[]
 *                                     boolean[]
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 */


















