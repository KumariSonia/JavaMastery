package LearningUdemy.streams;

import java.util.Arrays;
import java.util.List;

//get the even number from the list
public class EvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = Arrays.asList(10, 9, 8, 7, 5, 6, 2, 3, 4, 1);
		
		list.stream().filter(n->n%2==0).forEach(System.out::println);
	}

}
