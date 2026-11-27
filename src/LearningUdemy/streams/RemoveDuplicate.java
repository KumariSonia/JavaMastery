package LearningUdemy.streams;

import java.util.Arrays;
import java.util.List;

//remove diuplicate value

public class RemoveDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list = Arrays.asList(1,2,2,3,4,4,5);
		
		list.stream().distinct().forEach(System.out::println);

		
		List<String> fruits = Arrays.asList("apple","orange","banana","apple","banana");
		
		fruits.stream().distinct().forEach(System.out::println);
	}

}
