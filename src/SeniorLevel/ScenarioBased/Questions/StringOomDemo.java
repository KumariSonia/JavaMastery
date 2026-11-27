package SeniorLevel.ScenarioBased.Questions;

import java.util.ArrayList;
import java.util.List;

public class StringOomDemo {

	static List<String> store = new ArrayList<>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int i = 0;

		while (true) {
			String value = "user_" + i;
			store.add(value);
			i++;

			if (i % 100 == 0) {
				System.out.println("Created String : " + i);
			}
		}

	}

}
