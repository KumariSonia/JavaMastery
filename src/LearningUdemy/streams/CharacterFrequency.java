package LearningUdemy.streams;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//find the frequency of each character in given string using java 8 Stream

public class CharacterFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input  = "swiss";
		
		Map<Character, Long> charFrequency=
	
		input.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println(charFrequency);

	}

}
