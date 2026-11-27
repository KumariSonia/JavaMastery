package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//From the list of integer , find the frequency of each integer

public class Question10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = Arrays.asList(3,2,3,4,4,1,2,1,1,1,5,6,5);
		
		
		Map<Integer,Long> frequency =list.stream().collect(Collectors.groupingBy(num->num,Collectors.counting()));
		
		System.out.println(frequency);

	}

}
