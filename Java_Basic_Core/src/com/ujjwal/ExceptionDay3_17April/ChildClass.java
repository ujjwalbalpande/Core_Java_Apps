package com.ujjwal.ExceptionDay3_17April;

public class ChildClass extends ParentClass
{
	public void loadingClass (String a) throws ClassNotFoundException
	{
		
		if(a.isEmpty()||a==null) 
		{
			throw new IllegalArgumentException("Class name cannot be empty");
		}
		else
		{
			try
			{
				super.loadingClass(a);
			}
			catch(Exception e)
			{
				e.printStackTrace();
				System.out.println("Class loaded successfully:"+e);
			}
		}
			
//		Class<?> forName = Class.forName(a);
	}
}
