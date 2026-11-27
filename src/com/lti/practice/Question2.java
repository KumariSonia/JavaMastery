package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//from the list of integers find all the odd numbers and return their squares
public class Question2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = Arrays.asList(1,2,3,4,5);
		
		List<Integer> result = list.stream().filter(num->num%2==1).map(num->num*num).collect(Collectors.toList());
		
		System.out.println(result);

	}

}
