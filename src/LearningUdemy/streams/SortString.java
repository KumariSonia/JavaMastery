package LearningUdemy.streams;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

//sort the list of string in ascending or decending order

public class SortString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> fruits = Arrays.asList("mango", "orange", "banana", "apple", "kiwi");

		List<String> ascendingSorted = fruits.stream().sorted().collect(Collectors.toList());

		System.out.println(ascendingSorted);

		List<String> decendingSorted = fruits.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

		System.out.println(decendingSorted);
	}

}
