package LearningUdemy;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class WorkerClass implements Runnable{
	
	private String name;
	
	
	public WorkerClass(String name) {
		super();
		this.name = name;
	}



	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		System.out.println("Task started "+name);
		
		try {
			Thread.sleep(500);	
			
		} catch (InterruptedException e) {
			// TODO: handle exception
		}
		
		System.out.println("Task finished "+name);
		
	}
}

public class ExecuterServiceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ExecutorService service = Executors.newFixedThreadPool(2);
		
		service.submit(new WorkerClass("Task1"));
		service.submit(new WorkerClass("Task2"));
		service.submit(new WorkerClass("Task3"));
		
		service.shutdown();
		
	}

}
