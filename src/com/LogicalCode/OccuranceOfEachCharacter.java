package com.LogicalCode;
import java.util.*;
import java.util.Map.Entry;
public class OccuranceOfEachCharacter
{
  public static void main(String[] args)
  {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter String:");
	 String name=sc.next();
	 
	 HashMap<Character,Integer> hs=new HashMap<Character,Integer>();
	 for(int i=0;i<name.length();i++)
	 {
		 char ch=name.charAt(i);
		 if(hs.containsKey(ch))
		 {
			 hs.put(ch, hs.get(ch)+1);
		 }
		 else
		 {
			 hs.put(ch, 1);
		 }
		 
	 }
	 System.out.println("String Frequency:");
	 
	  Set<Entry<Character,Integer>> s=hs.entrySet();
	  for( Entry<Character,Integer>s1:s)
	  {
		  System.out.println(s1.getKey()+"= "+s1.getValue());
	  }
	  
  }
}
