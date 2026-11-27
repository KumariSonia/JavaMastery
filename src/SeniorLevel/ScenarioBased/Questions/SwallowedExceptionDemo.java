package SeniorLevel.ScenarioBased.Questions;

public class SwallowedExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {

			int result = 10 / 0;
			System.out.println(result);

		} catch (Exception e) {
			// TODO: handle exception
		}

		System.out.println("Program continues execution");
	}

}
