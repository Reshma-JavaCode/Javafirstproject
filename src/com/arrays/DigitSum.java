package com.arrays;

import java.util.ArrayList;

public class DigitSum {

	public static void main(String[] args) {

		int n=9875;//
		
		while(n>9)
		{
			int sum=0;
			while(n>0)
			{
				int rem=n%10;
				sum=sum+rem;
				n=n/10;
			}
			n=sum;
		}
		
		System.out.println(n);
	
	//Circular Elimination
		
	ArrayList<Integer> list=new ArrayList<>();
	
	int i=1;
	
	while(i<10)
	{
		list.add(i);
		i++;
	}
	System.out.println(list);
	System.out.println();
	int index=0,k=3;
	
	while(list.size()>1)
	{
		index= (index+k-1)%list.size();
		
		System.out.print(list.remove(index)+" ");
	}
	System.out.println("Survival " +list.get(0));
	
	}
}
