package LearningUdemy.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//find the second largest number using stream 

public class FindSecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 9, 8, 7, 5, 6, 2, 3, 4, 1);

		int secondLargest = list.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);

		System.out.println(secondLargest);
	}

}
