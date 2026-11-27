package SeniorLevel.ScenarioBased.Questions;

import java.util.concurrent.ConcurrentHashMap;

public class CuncurrentHashMapNullDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();
		
		try {
			map.put(null, "value");
			
		} catch (NullPointerException e) {
			// TODO: handle exception
			System.out.println("Nullkey not allowed..");
		}
		
		try {
			map.put("key", null);
		} catch (NullPointerException e) {
			// TODO: handle exception
			System.out.println("Null value not allowed ..");
		}

	}

}
