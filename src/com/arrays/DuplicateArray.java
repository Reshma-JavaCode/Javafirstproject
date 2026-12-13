package com.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Set;

public class DuplicateArray {

	public static void main(String[] args) {

		int empId[]= {10,20,20,10,30};//5
		int resId[]= new int[empId.length];
		int index=0;
		
		System.out.println("Employee Id's with duplicate Id's:");
		System.out.println(Arrays.toString(empId));
		
		for(int i=0;i<empId.length;i++)//0 to 4
		{
			
			boolean status=false;
			
			for(int j=0;j<index;j++)//0 =1 2 3 
			{
				
				if(empId[i]==resId[j])
				{
					status=true;
					break;
				}
				
			}
			
			if(!status)
			{
				resId[index]= empId[i];
				index++;
			}
		}
		
		// Remaining positions are already 0 by default
		System.out.println("Employee Id's without duplicate Id's:");
		System.out.println(Arrays.toString(resId));
		
		//OR
		
		Set<Integer> s=new HashSet<>();
		for(int i=0;i<empId.length;i++)
		{
			s.add(empId[i]);
				
		}
		System.out.println(s);
		
		
		//MAx Occurence
		HashMap<Integer,Integer> m=new HashMap<>();
		for(int i=0;i<empId.length;i++)
		{
			if(!m.containsKey(empId[i]))
			{
				m.put(empId[i], 1);
			}
			else
			{
				m.put(empId[i], m.get(empId[i])+1);
			}
				
		}
		System.out.println(m);//{20=2, 10=2, 30=1}
		
		int maxVal=-1,max=-1;
		for(Entry<Integer,Integer> es:m.entrySet())
		{
			if(max<es.getValue())//2
			{
				max=es.getKey();//2
				maxVal=es.getValue();
			}
		}
		
		System.out.println(max+" "+maxVal);
		
		
		
	}
}
