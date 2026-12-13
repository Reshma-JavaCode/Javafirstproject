package com.gutprogrammings;

import java.util.Map;
import java.util.stream.Collectors;

//Finding Duplicate chars in string
public class DuplicateCharUsingJava8 {

	public static void main(String[] args) {

		String s="Java Is Simple, Adv Java is More Simple";
		
		s=s.replaceAll("\\s", "").toLowerCase();
		
		Map<Character,Long> result= s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
		
		System.out.println(result);
		
		result.entrySet().stream().filter(entry->entry.getValue()>1).forEach(System.out::println);
	}

}
