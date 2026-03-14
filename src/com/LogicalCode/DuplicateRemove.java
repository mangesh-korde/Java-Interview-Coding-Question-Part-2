package com.LogicalCode;
import java.util.*;
public class DuplicateRemove
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Limit:");
		int n=sc.nextInt();
		
		int a[]=new int[n]; 
		
		System.out.println("Enter Values:");
		for(int i=0;i<a.length;i++)
		{
			int val=sc.nextInt();
			a[i]=val;
		}
       ArrayList<Integer> a1=new ArrayList<Integer>();
		for(int i=0;i<a.length;i++)
		{
			if(!a1.contains(a[i]))
			{
				a1.add(a[i]);
			}
		}
		System.out.println("Removing Duplicates:");
		for(int val:a1)
		{
			System.out.println(val+" ");
		}
	}

}
