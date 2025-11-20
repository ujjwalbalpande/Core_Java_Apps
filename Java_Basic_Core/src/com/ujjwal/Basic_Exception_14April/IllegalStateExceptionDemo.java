package com.ujjwal.Basic_Exception_14April;

public class IllegalStateExceptionDemo 
{
	static void throwIllegalException()
	{  
		try
		{  
		throw new IllegalStateException("MyException");  
		} 
		catch(IllegalStateException objA)
		{ 
		System.out.println("caught:" +objA);  
		} 
	}

	public static void main(String[] args)
	{
		System.out.println("Calling throwIllegalException from main method:");
		throwIllegalException();
	}
}
