package com.lti.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//you have List of lists . convert it into single list with all the elements .remove duplicates if any

public class Question17 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<List<Integer>> listOfLists = Arrays.asList(
	            Arrays.asList(1, 2, 3),
	            Arrays.asList(2, 3, 4),
	            Arrays.asList(4, 5, 6)
	        );
		
		List<Integer> list = listOfLists.stream().flatMap(listinner->listinner.stream()).distinct().collect((Collectors.toList()));
		
		System.out.println(list);
		
		
		

	}

}
