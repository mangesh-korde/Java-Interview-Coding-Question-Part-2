package com.LogicalCode;

import java.util.Scanner;

public class FirstNonRepeatCharacter 
{

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String:");
		String str=sc.next();
		
		int j;
		
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			boolean isunique=true;
			
			for(j=0;j<str.length();j++)
			{
				if(i!=j && str.charAt(i)==str.charAt(j))
				{
					isunique=false;
					break;
				}
			}
			if(isunique)
			{
				System.out.println("First Non Repeating Character:"+ch);
			     break;
			}
		}
	}

}
