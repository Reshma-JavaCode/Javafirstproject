package com.stringhandling;

import java.util.Arrays;
import java.util.Scanner;

//listen-> silent
//race->care
public class Anagram1 {
//dad-add
	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter 1st string:");//DAD		
		String s1=sc.next().toLowerCase();
		
		System.out.println("Enter 2nd string:");//ADD
		String s2=sc.next().toLowerCase();
		
		//char array
		char[] ch1=s1.toCharArray();//{d,a,d}
		char[] ch2=s2.toCharArray();//{a,d,d}
		
		if(s1.length()==s2.length())
		{
			//sort
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			
			//compare
			if(Arrays.equals(ch1,ch2))
			{
				System.out.println("Anagram");
			}
			else
				System.out.println("Not Anagram");
		}
		else
			System.out.println("Not Anagram");
	}

}
