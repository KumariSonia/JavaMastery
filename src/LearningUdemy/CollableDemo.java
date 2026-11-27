package LearningUdemy;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class SumTask implements Callable<Integer> {

	@Override
	public Integer call() throws Exception {
		// TODO Auto-generated method stub

		int sum = 0;
		for (int i = 1; i <= 100; i++) {
			sum += i;
		}
		return sum;
	}

}

public class CollableDemo {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		
		ExecutorService service =Executors.newSingleThreadExecutor();
		
		Future<Integer> future = service.submit(new SumTask());
		
		System.out.println("Main thread : waiting for result ");
		
		int result = future.get();
		
		System.out.println("Result from future : "+result);
		service.shutdown();

	}

}
