package com.gutprogrammings;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class DuplicateCharInString {

	public static void main(String[] args) {

		String s="Java is simple,Advance java is more simple";
		
		s=s.replaceAll("\\s", "").toLowerCase();
		
		Map<Character,Long> m=s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(m);
		
	
		m.entrySet().stream().filter(entry->entry.getValue()>1).forEach(System.out::println);
		
	System.out.println("\n");
		
		HashMap<Character,Integer> res=new HashMap<>();
		
		for(int i=0;i<s.length();i++)
		{
			char ch= s.charAt(i);
			
			//map.getOrDefault(key, defaultValue);
			// Its purpose is to get the value associated with a key; 
			//if the key doesn't exist, return a default value.
			res.put(ch, res.getOrDefault(ch, 0) + 1);
			
//			if(! (res.containsKey(ch)) )
//			{
//				res.put(ch, 1);
//			}
//			else
//			{
//				res.put(ch, res.get(ch)+1);
//			}
		}
		
		for(Entry<Character,Integer> es: res.entrySet())
		{
			if(es.getValue()>1)
			System.out.println(es.getKey()+" "+es.getValue());
		}
	}

}
