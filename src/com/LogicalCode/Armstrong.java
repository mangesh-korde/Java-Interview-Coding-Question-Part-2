package com.LogicalCode;
import java.util.*;

public class Armstrong {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter Number:");
		int n=sc.nextInt();
		int n1=n;
		int sum=0;
		while(n>0)
		{
			int rem=n%10;
			sum=sum+(rem*rem*rem);
			n=n/10;
			
		}
		if(n1==sum)
			System.out.println("Number Is Armstrong..");
		else
			System.out.println("Not Armstrong");
	}

}
