package LearningUdemy;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public class ThreadSafeCollectionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<String> synchronizedSet = Collections.synchronizedSet(new HashSet<>());
		
		synchronizedSet.add("Sonia");
		synchronizedSet.add("pranay");
		
		System.out.println("synchronizedSet "+synchronizedSet);
		
		Set<String> concurrentSet = ConcurrentHashMap.newKeySet();
		
		concurrentSet.add("Sonia2.0");
		concurrentSet.add("Pranay2.0");
		
		System.out.println("concurrentSet "+concurrentSet);
		
		Set<String> copyOnWriteSet = new CopyOnWriteArraySet<>();
		concurrentSet.add("jr Sonia");
		copyOnWriteSet.add("jr Pranay");
		
		System.out.println("copyOnWriteSet "+copyOnWriteSet);
		
		System.out.println("concurrentSet "+concurrentSet);

	}

}
