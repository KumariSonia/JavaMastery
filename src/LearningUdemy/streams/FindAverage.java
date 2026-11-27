package LearningUdemy.streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

//find average of a given list using java8 stream

public class FindAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

		Double d

				= list.stream().mapToInt(Integer::intValue).average().orElse(0);
		
		System.out.println(d);

	}

}
