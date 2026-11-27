package LearningUdemy.streams;

import java.util.Arrays;
import java.util.List;

//Convert a list of String to upperCase and lowerCase

public class StringCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> fruits = Arrays.asList("mango", "orange", "banana", "apple", "kiwi");

		System.out.println(fruits.stream().map(word -> word.toUpperCase()).toList());
		System.out.println(fruits.stream().map(word -> word.toLowerCase()).toList());

	}

}
