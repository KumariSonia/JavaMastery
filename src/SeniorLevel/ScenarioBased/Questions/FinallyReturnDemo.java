package SeniorLevel.ScenarioBased.Questions;

public class FinallyReturnDemo {

	static int getValue() {
		try {
			return 10;

		} finally {
			// TODO: handle finally clause
			System.out.println("Finally block executed");
			return 20;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result = getValue();
		System.out.println("returned value : " + result);

	}

}
