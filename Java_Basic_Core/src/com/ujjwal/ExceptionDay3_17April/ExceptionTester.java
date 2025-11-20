package com.ujjwal.ExceptionDay3_17April;

import java.util.Scanner;

public class ExceptionTester {

	public static void main(String[] args) throws ClassNotFoundException 
	{
		Scanner sc = new Scanner(System.in);
		ChildClass cls = new ChildClass();
		cls.loadingClass("java.lang.String");

	}

}
