package com.ujjwal.Arrays_20May;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo1
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("--------------Search elements in Array--------------");
		System.out.println("====================================================");
		System.out.print("Enter the size of Array :");
		int size = sc.nextInt();
		int arr[]= new int[size];
		
		System.out.println("Enter the "+size+" number of element Array :");
		
		for(int i=0 ; i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
		}
		//System.out.println(Arrays.toString(arr));

		for (int j = 0; j < arr.length; j++)
		{
			System.out.print(arr[j] + " | ");
		}
		System.out.println("=========================================");
		System.out.print("Enter searching element: ");
		int num = sc.nextInt();
		
		Arrays.sort(arr);
		
		Arrays.binarySearch(arr, num);
		
	
			
		}

		
		
	

}
