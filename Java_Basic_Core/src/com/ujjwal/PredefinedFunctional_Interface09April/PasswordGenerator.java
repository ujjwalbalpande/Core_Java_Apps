package com.ujjwal.PredefinedFunctional_Interface09April;

import java.util.function.Supplier;
import java.util.Random;

public class PasswordGenerator 
{

	public static void main(String[] args)
	{
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; 
		String lower = "abcdefghijklmnopqrstuvwxyz"; 
		String digits = "0123456789"; 
		String special = "@#$%!&*";
		String password = upper + lower + digits + special;
		
		Supplier<String> passwordSupplier = ()->{
			String p ="";
			Random random = new Random();
			for(int i=0; i<10; i++) {
				p += password.charAt(random.nextInt(password.length()));
				
			}
			return p;
		};

		System.out.println(passwordSupplier.get());
	}

}
