package LearningUdemy.streams;

import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//Reverse Each word of a string
public class ReverseWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "Hello to Sonia World";

		String reverse = Stream.of(input.split(" ")).map(word -> new StringBuilder(word).reverse().toString())
				.collect(Collectors.joining(" "));
		
		System.out.println(reverse);
	}

}
