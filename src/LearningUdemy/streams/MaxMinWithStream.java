package LearningUdemy.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//find the maximum number and minimum number using stream

public class MaxMinWithStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 9, 8, 7, 5, 6, 2, 3, 4, 1);

//		int min = list.stream().sorted().findFirst().orElse(0);
//
//		System.out.println(min);
//
//		int max = list.stream().sorted(Comparator.reverseOrder()).findFirst().orElse(0);
//
//		System.out.println(max);

		int max = list.stream().mapToInt(n -> (int) n).max().getAsInt();

		System.out.println(max);

		int min = list.stream().mapToInt(Integer::intValue).min().getAsInt();

		System.out.println(min);

	}

}
