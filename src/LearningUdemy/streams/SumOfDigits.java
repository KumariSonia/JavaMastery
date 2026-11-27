package LearningUdemy.streams;

//find the sum of all digits present in the given number
public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number = 123;

//		int sum
//		=String.valueOf(number).chars().map(c -> Character.getNumericValue(c)).sum();
//		
//		System.out.println(sum);

		int sum = String.valueOf(number).chars().map(Character::getNumericValue).sum();

		System.out.println(sum);

	}

}
