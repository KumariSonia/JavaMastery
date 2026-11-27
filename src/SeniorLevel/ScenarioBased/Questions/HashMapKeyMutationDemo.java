package SeniorLevel.ScenarioBased.Questions;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class CacheKey {
	int userId;

	CacheKey(int userId) {
		this.userId = userId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(userId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CacheKey other = (CacheKey) obj;
		return userId == other.userId;
	}

}

public class HashMapKeyMutationDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<CacheKey, String> cache = new HashMap<>();

		CacheKey key = new CacheKey(1);
		cache.put(key, "data for user1");

		System.out.println("Before mutation: " + cache.get(key));

		// muting key after insertion

		key.userId = 2;

		System.out.println("After mutation: " + cache.get(key));

		System.out.println("Map size: " + cache.size());

	}

}
