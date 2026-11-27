package com.lti.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

//Given a list of integers, find all duplicate elements.
//1, 2, 3, 2, 4, 1, 5, 3, 6
public class DuplicateElement {
	
	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3, 6);
		
		Set<Integer> set = new HashSet<>();
		
		List<Integer> duplicates =list.stream().filter(n->!set.add(n)).distinct().collect(Collectors.toList());
		
//		Set<Integer> duplicates= list.stream().collect(
//				Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().filter(e->e.getValue()>1).
//				map(Map.Entry::getKey).collect(Collectors.toSet());
		
		System.out.println("Duplicate elements : "+duplicates);
	}

}
