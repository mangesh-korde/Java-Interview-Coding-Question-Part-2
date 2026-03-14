package com.LogicalCode;

import java.util.Scanner;

public class LargestAndSmallestInArray 
{

	public static void main(String[]args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Limit:");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		System.out.println("Enter N Numbers:");
		for(int i=0;i<a.length;i++)
		{
			int val=sc.nextInt();
			a[i]=val;
		}
		int large=a[0];
		int small=a[0];
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>large)
				large=a[i];
			if(a[i]<small)
				small=a[i];
		}
		System.out.println("Large Number :"+large);
		System.out.println("Small :"+small);
	}

}
