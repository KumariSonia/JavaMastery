package LearningUdemy.streams;

import java.util.Arrays;
import java.util.List;

//find the square of fisrt three even numbers using java8

public class FindSquare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

		numbers.stream().filter(n -> n % 2 == 0).limit(3).map(n -> n * n).forEach(System.out::println);
	}

}
