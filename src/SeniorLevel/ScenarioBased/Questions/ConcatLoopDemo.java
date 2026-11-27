package SeniorLevel.ScenarioBased.Questions;

public class ConcatLoopDemo {

	// Bad approach

	static String badConcat(int n) {
		String result = "";
		for (int i = 0; i < n; i++) {
			result = result + i; // created new string in every iteration
		}
		return result;
	}

	// Good approcah

	static String goodConcat(int n) {
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < n; i++) {
			result.append(i); //modifies same buffer
		}
		return result.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(badConcat(5));
		System.out.println(goodConcat(5));

	}

}
