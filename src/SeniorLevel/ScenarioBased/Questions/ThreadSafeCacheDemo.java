package SeniorLevel.ScenarioBased.Questions;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

class InMemoryCache<K, V> {
	private final ConcurrentHashMap<K, V> cache = new ConcurrentHashMap<>();

	public V get(K key) {
		return cache.get(key);
	}

	public void put(K key, V value) {
		cache.put(key, value);
	}

	public void remove(K key) {
		cache.remove(key);
	}

	public V getOrCompute(K key, Function<K, V> loader) {
		return cache.computeIfAbsent(key, loader);

	}

}

public class ThreadSafeCacheDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		InMemoryCache<String, String> cache = new InMemoryCache();

		Runnable task = () -> {
			String value = cache.getOrCompute("user1", key -> {
				System.out.println("Loading value for " + key);
				return "Data for " + key;
			});

			System.out.println(Thread.currentThread().getName() + " got: " + value);
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		

	}

}
