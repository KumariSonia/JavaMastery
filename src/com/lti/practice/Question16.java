package com.lti.practice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

//Given two list find the common elemnet between them

public class Question16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list1 = Arrays.asList(1,2,3,4);
		List<Integer> list2 = Arrays.asList(3,4,5,6);
		
//		List<Integer> list = list1.stream().filter(list2::contains).collect(Collectors.toList()); //here list2 will take O(n)
		
		Set<Integer> set = new HashSet<>(list2);
		
		List<Integer> list = list1.stream().filter(set::contains).collect(Collectors.toList()); //here set will take O(1)
		
		
		
		System.out.println(list);
		

	}

}
