package com.LogicalCode;
import java.util.*;
public class CountVowelsAndConsonants
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
	    System.out.println("Enter String:");
	    String str=sc.next();
	    
	    int cons=0;
	    int v=0;
	    
	   String str1=str.toLowerCase();
	    for(int i=0;i<str1.length();i++)
	    {
	    
	    	  char ch=str1.charAt(i);
	    	  
	    	 if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
	    		  v+=1;
	    	 else
	    		 cons+=1;
	    }
	    System.out.println("Consonants:"+cons);
        System.out.println("Vowels :"+v);
	}

}
