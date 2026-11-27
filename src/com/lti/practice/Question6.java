package com.lti.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//from the list of string , find the longest string in list
public class Question6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
List<String> list= Arrays.asList("Java","SpringBoot","API");

String maxLengthString = list.stream().max(Comparator.comparing(str->str.length())).orElse(null);

System.out.println(maxLengthString);
	}

}
