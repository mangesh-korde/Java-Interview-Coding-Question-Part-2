package com.LogicalCode;

import java.util.Scanner;

public class StringPalindrome 
{

	public static void main(String[] args) 
	{
	
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter String:");
      String s=sc.next();
      
      
      int length=s.length();
      int i=0;
      int j=length-1;
      int flag=0;
        while(i<j)
        {
        	   char ch=s.charAt(i);
        	   char ch1=s.charAt(j);
        	  if(!(ch==ch1))
        	  {
        		  flag=1;
        		  break;
        	  }
        	  i++;
        	  j--;
        }
        if(flag==1)
        	  System.out.println("Not palindrome...");
        else
        	 System.out.println("Palindrome");
	}

}
