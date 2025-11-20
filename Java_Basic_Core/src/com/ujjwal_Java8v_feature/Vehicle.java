package com.ujjwal_Java8v_feature;

public interface Vehicle 
{
	void run();
	void horn();
	default void digitalMeter()
	{
		System.out.println("Digital meter is coming soon...");
	}
}
