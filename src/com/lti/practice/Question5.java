package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Divide a number into even and odd
public class Question5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = Arrays.asList(1,2,3,4,5);
		
	Map<Boolean,List<Integer>> result=	list.stream().collect(Collectors.partitioningBy(num -> num%2==0));
	
	System.out.println(result);

	}

}
