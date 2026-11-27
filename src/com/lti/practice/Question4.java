package com.lti.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//fimd the second highest number in the list
public class Question4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = Arrays.asList(20,10,10,45,30,45,5,20);
		
		Integer secondHighest = list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
		System.out.println(secondHighest);

	}

}
