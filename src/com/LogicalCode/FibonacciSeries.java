package com.LogicalCode;
import java.util.*;
public class FibonacciSeries 
{
     public static int recurssion(int n)
     {
    	   if(n==1 || n==0)
    		    return n;
    	   
    	   return recurssion(n-1)+recurssion(n-2);
     }
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number of terms to print:");
		int n=sc.nextInt();
		
		
		int a=0;
		int b=1;
		System.out.print(a+" , "+b+" , ");
		for(int i=2;i<n;i++)
		{
			System.out.print(FibonacciSeries.recurssion(i)+" , ");
		}
		

	}

}
